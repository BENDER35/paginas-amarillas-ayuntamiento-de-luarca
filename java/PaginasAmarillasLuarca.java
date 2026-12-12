import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Páginas Amarillas del Ayuntamiento de Luarca — versión Linux (Java).
 *
 * Busca contactos y personas de referencia del Ayuntamiento de Valdés
 * (Luarca) en datos/datos.json. Sin dependencias externas: solo JDK.
 *
 * Uso:
 *   java PaginasAmarillasLuarca --help
 *   java PaginasAmarillasLuarca --listar
 *   java PaginasAmarillasLuarca --buscar alcalde
 *   java PaginasAmarillasLuarca --area hacienda
 *   java PaginasAmarillasLuarca --grupo popular
 *   java PaginasAmarillasLuarca --probar          (autoprueba)
 *   java PaginasAmarillasLuarca                  (modo interactivo)
 *
 * La ruta de los datos se puede forzar con la variable de entorno
 * PAGINAS_LUARCA_JSON. Si no se encuentra el archivo, se usan los datos
 * de emergencia incrustados en DatosEmergencia.java.
 */
public class PaginasAmarillasLuarca {

    static final String NOMBRE_PROGRAMA = "Páginas Amarillas del Ayuntamiento de Luarca";
    static final String VERSION = "1.0.0";

    /** Un contacto: todos los campos son texto (así el JSON es plano y fácil de editar). */
    static final class Contacto {
        String id = "", nombre = "", tipo = "", cargo = "", area = "", grupo = "";
        String telefono = "", email = "", direccion = "", web = "", horario = "";
        String notas = "", palabrasClave = "";

        String textoBuscable() {
            return normalizar(String.join(" ", id, nombre, tipo, cargo, area, grupo,
                    telefono, email, direccion, web, notas, palabrasClave));
        }
    }

    private final List<Contacto> contactos = new ArrayList<>();
    private String origenDatos = "(sin cargar)";

    // ------------------------------------------------------------------ main

    public static void main(String[] args) {
        PaginasAmarillasLuarca app = new PaginasAmarillasLuarca();
        app.cargarDatos();
        int codigo = app.ejecutar(args);
        if (codigo != 0) System.exit(codigo);
    }

    int ejecutar(String[] args) {
        boolean json = false;
        List<String> pos = new ArrayList<>();
        for (String a : args) {
            if (a.equals("--json")) json = true;
            else pos.add(a);
        }
        if (pos.isEmpty()) {
            if (json) { imprimirJson(contactos); return 0; }
            return interactivo();
        }
        String cmd = pos.get(0).toLowerCase(Locale.ROOT);
        String resto = pos.size() > 1 ? String.join(" ", pos.subList(1, pos.size())) : "";

        switch (cmd) {
            case "--help": case "-h": case "help": case "ayuda":
                imprimirAyuda();
                return 0;
            case "--listar": case "listar": case "lista": case "todos":
                if (json) imprimirJson(contactos); else imprimirLista(contactos);
                return 0;
            case "--buscar": case "buscar": case "-b":
                return buscarYMostrar(resto, json, "todos");
            case "--area": case "area": case "área":
                return buscarYMostrar(resto, json, "area");
            case "--cargo": case "cargo":
                return buscarYMostrar(resto, json, "cargo");
            case "--grupo": case "grupo":
                return buscarYMostrar(resto, json, "grupo");
            case "--id":
                List<Contacto> r = porId(resto.trim());
                if (json) imprimirJson(r); else imprimirLista(r);
                return 0;
            case "--probar": case "probar": case "--test":
                return probar() ? 0 : 1;
            default:
                // "java ... alcalde" equivale a "buscar alcalde"
                return buscarYMostrar(String.join(" ", pos), json, "todos");
        }
    }

    // ------------------------------------------------------------------ carga

    void cargarDatos() {
        Path ruta = buscarArchivoDatos();
        try {
            String contenido;
            if (ruta != null) {
                contenido = Files.readString(ruta, StandardCharsets.UTF_8);
                origenDatos = ruta.toAbsolutePath().toString();
            } else {
                contenido = DatosEmergencia.JSON;
                origenDatos = "datos incrustados de emergencia (DatosEmergencia.java)";
            }
            contactos.addAll(parsearJson(contenido));
            contactos.sort(Comparator.comparing(c -> normalizar(c.nombre)));
        } catch (IOException e) {
            System.err.println("Aviso: no se pudieron leer los datos externos (" + e.getMessage()
                    + "); se usan los datos incrustados de emergencia.");
            contactos.addAll(parsearJson(DatosEmergencia.JSON));
            origenDatos = "datos incrustados de emergencia";
        }
    }

    static Path buscarArchivoDatos() {
        List<Path> candidatos = new ArrayList<>();
        String env = System.getenv("PAGINAS_LUARCA_JSON");
        if (env != null && !env.isBlank()) candidatos.add(Path.of(env));
        Path cwd = Path.of("").toAbsolutePath();
        candidatos.add(cwd.resolve("datos/datos.json"));
        candidatos.add(cwd.resolve("datos.json"));
        // Subir hasta 4 niveles buscando ../datos/datos.json (útil al ejecutar desde java/)
        Path p = cwd;
        for (int i = 0; i < 4 && p != null; i++) {
            candidatos.add(p.resolve("datos/datos.json"));
            candidatos.add(p.resolve("datos.json"));
            p = p.getParent();
        }
        try {
            Path clase = Path.of(PaginasAmarillasLuarca.class.getProtectionDomain()
                    .getCodeSource().getLocation().toURI());
            Path dir = Files.isDirectory(clase) ? clase : clase.getParent();
            for (int i = 0; i < 4 && dir != null; i++) {
                candidatos.add(dir.resolve("datos/datos.json"));
                candidatos.add(dir.resolve("datos.json"));
                candidatos.add(dir.resolve("../datos/datos.json"));
                dir = dir.getParent();
            }
        } catch (Exception ignored) { /* sin code source: se ignora */ }
        Set<String> vistos = new TreeSet<>();
        for (Path c : candidatos) {
            try {
                Path abs = c.toAbsolutePath().normalize();
                if (vistos.add(abs.toString()) && Files.isRegularFile(abs)) return abs;
            } catch (Exception ignored) { }
        }
        return null;
    }

    /**
     * Parser mínimo para NUESTRO JSON: objetos planos {"clave": "valor", ...}
     * sin anidamiento. Es deliberadamente simple y didáctico; para JSON
     * arbitrario habría que usar una librería.
     */
    static List<Contacto> parsearJson(String texto) {
        List<Contacto> salida = new ArrayList<>();
        Matcher objetos = Pattern.compile("\\{([^{}]*)\\}").matcher(texto);
        Pattern par = Pattern.compile("\"([^\"]+)\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])*)\"");
        while (objetos.find()) {
            String cuerpo = objetos.group(1);
            Map<String, String> campos = new LinkedHashMap<>();
            Matcher m = par.matcher(cuerpo);
            while (m.find()) campos.put(m.group(1), desescapar(m.group(2)));
            if (!campos.containsKey("nombre") && !campos.containsKey("telefono")) continue; // cabecera del archivo
            Contacto c = new Contacto();
            c.id = campos.getOrDefault("id", "");
            c.nombre = campos.getOrDefault("nombre", "");
            c.tipo = campos.getOrDefault("tipo", "");
            c.cargo = campos.getOrDefault("cargo", "");
            c.area = campos.getOrDefault("area", "");
            c.grupo = campos.getOrDefault("grupo", "");
            c.telefono = campos.getOrDefault("telefono", "");
            c.email = campos.getOrDefault("email", "");
            c.direccion = campos.getOrDefault("direccion", "");
            c.web = campos.getOrDefault("web", "");
            c.horario = campos.getOrDefault("horario", "");
            c.notas = campos.getOrDefault("notas", "");
            c.palabrasClave = campos.getOrDefault("palabrasClave", "");
            salida.add(c);
        }
        return salida;
    }

    static String desescapar(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '\\' && i + 1 < s.length()) {
                char sig = s.charAt(++i);
                switch (sig) {
                    case 'n' -> sb.append('\n');
                    case 't' -> sb.append('\t');
                    case 'r' -> sb.append('\r');
                    case 'u' -> {
                        if (i + 4 < s.length()) {
                            sb.append((char) Integer.parseInt(s.substring(i + 1, i + 5), 16));
                            i += 4;
                        }
                    }
                    default -> sb.append(sig);
                }
            } else sb.append(ch);
        }
        return sb.toString();
    }

    // ------------------------------------------------------------------ búsqueda

    static String normalizar(String s) {
        if (s == null) return "";
        String nfd = Normalizer.normalize(s, Normalizer.Form.NFD);
        return nfd.replaceAll("\\p{Mn}+", "").toLowerCase(Locale.ROOT).trim();
    }

    List<Contacto> buscar(String consulta) {
        return buscar(consulta, "todos");
    }

    List<Contacto> buscar(String consulta, String campo) {
        String q = normalizar(consulta);
        List<Contacto> r = new ArrayList<>();
        if (q.isEmpty()) return r;
        String[] tokens = q.split("\\s+");
        for (Contacto c : contactos) {
            String texto;
            switch (campo) {
                case "area" -> texto = normalizar(c.area);
                case "cargo" -> texto = normalizar(c.cargo + " " + c.area + " " + c.tipo);
                case "grupo" -> texto = normalizar(c.grupo);
                default -> texto = c.textoBuscable();
            }
            boolean ok = true;
            for (String t : tokens) if (!texto.contains(t)) { ok = false; break; }
            if (ok) r.add(c);
        }
        return r;
    }

    List<Contacto> porId(String id) {
        List<Contacto> r = new ArrayList<>();
        for (Contacto c : contactos) if (c.id.equalsIgnoreCase(id)) r.add(c);
        return r;
    }

    int buscarYMostrar(String consulta, boolean json, String campo) {
        if (consulta == null || consulta.isBlank()) {
            System.err.println("Escribe qué quieres buscar. Ejemplo: --buscar alcalde");
            return 2;
        }
        List<Contacto> r = buscar(consulta, campo);
        if (json) imprimirJson(r);
        else {
            System.out.println("Búsqueda (" + campo + "): «" + consulta + "» — " + r.size() + " resultado(s)");
            imprimirLista(r);
        }
        return 0;
    }

    // ------------------------------------------------------------------ salida

    void imprimirLista(List<Contacto> lista) {
        if (lista.isEmpty()) {
            System.out.println("Sin resultados. Pruebe con --listar o con otra palabra (sin acentos también vale).");
            return;
        }
        for (int i = 0; i < lista.size(); i++) {
            Contacto c = lista.get(i);
            System.out.println("--------------------------------------------------");
            System.out.printf("%d. %s [%s]%n", i + 1, c.nombre, c.tipo.isEmpty() ? "Contacto" : c.tipo);
            if (!c.cargo.isBlank()) System.out.println("   Cargo/área: " + c.cargo + (!c.area.isBlank() ? " — " + c.area : ""));
            if (!c.grupo.isBlank()) System.out.println("   Grupo: " + c.grupo);
            if (!c.telefono.isBlank()) System.out.println("   Teléfono: " + c.telefono);
            if (!c.email.isBlank()) System.out.println("   Correo: " + c.email);
            if (!c.direccion.isBlank()) System.out.println("   Dirección: " + c.direccion);
            if (!c.web.isBlank()) System.out.println("   Web: " + c.web);
            if (!c.horario.isBlank()) System.out.println("   Horario: " + c.horario);
            if (!c.notas.isBlank()) System.out.println("   Notas: " + c.notas);
        }
        System.out.println("--------------------------------------------------");
        System.out.println(lista.size() + " contacto(s). Fuente de datos: " + origenDatos);
    }

    void imprimirJson(List<Contacto> lista) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for (int i = 0; i < lista.size(); i++) {
            Contacto c = lista.get(i);
            Map<String, String> f = new LinkedHashMap<>();
            f.put("id", c.id); f.put("nombre", c.nombre); f.put("tipo", c.tipo);
            f.put("cargo", c.cargo); f.put("area", c.area); f.put("grupo", c.grupo);
            f.put("telefono", c.telefono); f.put("email", c.email);
            f.put("direccion", c.direccion); f.put("web", c.web);
            f.put("horario", c.horario); f.put("notas", c.notas);
            sb.append("  {");
            boolean primero = true;
            for (Map.Entry<String, String> e : f.entrySet()) {
                if (!primero) sb.append(", ");
                primero = false;
                sb.append('"').append(e.getKey()).append("\": \"").append(escaparJson(e.getValue())).append('"');
            }
            sb.append('}');
            if (i < lista.size() - 1) sb.append(',');
            sb.append('\n');
        }
        sb.append("]\n");
        System.out.print(sb);
    }

    static String escaparJson(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"")
                .replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
    }

    void imprimirAyuda() {
        System.out.println(NOMBRE_PROGRAMA + "  v" + VERSION + "  (Linux / Java)");
        System.out.println("Busca contactos y personas de referencia del Ayuntamiento de Valdés (Luarca).");
        System.out.println();
        System.out.println("Uso:");
        System.out.println("  java PaginasAmarillasLuarca --listar                  Lista todos los contactos");
        System.out.println("  java PaginasAmarillasLuarca --buscar <texto>          Busca por nombre, cargo, área o palabras clave");
        System.out.println("  java PaginasAmarillasLuarca --area <texto>            Filtra por área (ej.: hacienda)");
        System.out.println("  java PaginasAmarillasLuarca --cargo <texto>           Filtra por cargo (ej.: alcalde)");
        System.out.println("  java PaginasAmarillasLuarca --grupo <texto>           Filtra por grupo municipal (ej.: popular)");
        System.out.println("  java PaginasAmarillasLuarca --id <id>                 Muestra un contacto por su identificador");
        System.out.println("  java PaginasAmarillasLuarca --probar                  Ejecuta la autoprueba");
        System.out.println("  java PaginasAmarillasLuarca                          Modo interactivo");
        System.out.println("  Añade --json a --listar/--buscar para obtener JSON.");
        System.out.println();
        System.out.println("Sin archivo datos/datos.json se usan los datos incrustados de emergencia.");
        System.out.println("Datos externos (opcional): variable PAGINAS_LUARCA_JSON=ruta/a/datos.json");
        System.out.println("Fuente pública: https://www.valdes.es (tel. 985 640 085 · buzon@ayto-valdes.net)");
    }

    // ------------------------------------------------------------------ interactivo

    int interactivo() {
        System.out.println(NOMBRE_PROGRAMA + "  v" + VERSION);
        System.out.println("Escriba «buscar <texto>», «listar», «area <texto>», «ayuda» o «salir».");
        BufferedReader lector = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        try {
            String linea;
            while ((linea = lector.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty()) continue;
                String bajo = linea.toLowerCase(Locale.ROOT);
                if (bajo.equals("salir") || bajo.equals("exit") || bajo.equals("fin")) break;
                if (bajo.equals("ayuda") || bajo.equals("help") || bajo.equals("--help")) { imprimirAyuda(); continue; }
                if (bajo.equals("listar") || bajo.equals("lista") || bajo.equals("todos")) { imprimirLista(contactos); continue; }
                if (bajo.startsWith("buscar ")) { imprimirLista(buscar(linea.substring(7))); continue; }
                if (bajo.startsWith("area ") || bajo.startsWith("área ")) { imprimirLista(buscar(linea.substring(5), "area")); continue; }
                if (bajo.startsWith("grupo ")) { imprimirLista(buscar(linea.substring(6), "grupo")); continue; }
                if (bajo.startsWith("cargo ")) { imprimirLista(buscar(linea.substring(6), "cargo")); continue; }
                // texto suelto = búsqueda libre
                imprimirLista(buscar(linea));
            }
        } catch (IOException e) {
            System.err.println("Error leyendo la entrada: " + e.getMessage());
            return 1;
        }
        return 0;
    }

    // ------------------------------------------------------------------ autoprueba

    boolean probar() {
        List<String> fallos = new ArrayList<>();
        System.out.println("== Autoprueba: " + NOMBRE_PROGRAMA + " (Java) ==");
        System.out.println("Origen de datos: " + origenDatos);
        System.out.println("Contactos cargados: " + contactos.size());
        if (contactos.size() < 20) fallos.add("se esperaban al menos 20 contactos y hay " + contactos.size());

        verificar(fallos, "buscar 'alcalde' encuentra al alcalde",
                buscar("alcalde").stream().anyMatch(c -> c.id.equals("oscar-perez-suarez")));
        verificar(fallos, "buscar 'oscar' (sin acento) encuentra a Óscar Pérez Suárez",
                buscar("oscar").size() >= 1);
        verificar(fallos, "buscar 'gil' encuentra a María Sandra Gil López",
                buscar("gil").stream().anyMatch(c -> c.nombre.contains("Gil López")));
        verificar(fallos, "buscar 'hacienda' encuentra Hacienda / responsable",
                buscar("hacienda").size() >= 2);
        verificar(fallos, "buscar 'popular' encuentra al grupo PP",
                buscar("popular").size() >= 4);
        verificar(fallos, "área 'servicios sociales' filtra por área",
                !buscar("servicios sociales", "area").isEmpty());
        verificar(fallos, "grupo 'foro' encuentra a Foro Asturias",
                buscar("foro", "grupo").size() >= 1);
        verificar(fallos, "texto inexistente da 0 resultados (sin romper)",
                buscar("zz-no-existe-999").isEmpty());
        verificar(fallos, "teléfono general 985 640 085 presente",
                contactos.stream().anyMatch(c -> c.telefono.replace(" ", "").contains("985640085")));

        if (fallos.isEmpty()) {
            System.out.println("RESULTADO: TODAS LAS PRUEBAS SUPERADAS (" + contactos.size() + " contactos)");
            return true;
        }
        System.out.println("RESULTADO: FALLOS:");
        for (String f : fallos) System.out.println("  - " + f);
        return false;
    }

    static void verificar(List<String> fallos, String descripcion, boolean ok) {
        System.out.println((ok ? "  OK   " : "  FALLO ") + descripcion);
        if (!ok) fallos.add(descripcion);
    }
}
