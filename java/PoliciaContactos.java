import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PoliciaContactos {

    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36";

    // URLs principales y redirects conocidos de la Policía Nacional
    private static final String[] URLS_PRINCIPALES = {
        "https://www.policia.es",
        "http://www.policia.es/_es/index.php",
        "https://www.policia.es/servicios",
        "https://www.policia.es/para-ciudadanos"
    };

    public static void main(String[] args) throws Exception {
        System.out.println("=== Búsqueda de datos de contacto - Policía Nacional ===\n");

        // Intentar cada URL hasta que una funcione
        boolean exito = false;
        for (String urlBase : URLS_PRINCIPALES) {
            if (exito) break;
            System.out.println("Probando URL: " + urlBase);
            try {
                String html = fetchHtml(urlBase);
                System.out.println("Título: " + extractTitle(html));

                System.out.println("Teléfonos de contacto:");
                extractPhones(html);

                System.out.println("Correos electrónicos:");
                extractEmails(html);

                System.out.println("Direcciones:");
                extractAddresses(html);

                System.out.println(new String(new char[80]).replace("\0", "-"));
                exito = true;
            } catch (Exception e) {
                System.out.println("  Falló: " + (e.getMessage() != null ? e.getMessage() : "unknown error"));
            }
        }

        if (!exito) {
            System.out.println("Advertencia: No se pudo acceder a ninguna URL de contacto.");
            System.out.println("Los scripts están diseñados para funcionar cuando la web esté disponible.");
        }

        System.out.println("\n=== Fin de la búsqueda ===");
    }

    private static String fetchHtml(String urlString) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("User-Agent", USER_AGENT);
        conn.setInstanceFollowRedirects(true);
        conn.setConnectTimeout(10000);
        conn.setReadTimeout(10000);
        conn.connect();

        int responseCode = conn.getResponseCode();

        if (responseCode != HttpURLConnection.HTTP_OK) {
            throw new RuntimeException("HTTP error code: " + responseCode);
        }

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String inputLine;

        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();
        conn.disconnect();
        return response.toString();
    }

    private static String extractTitle(String html) {
        Pattern p = Pattern.compile("<title>(.*?)</title>", Pattern.CASE_INSENSITIVE);
        Matcher m = p.matcher(html);
        if (m.find()) {
            return m.group(1);
        }
        return "Sin título";
    }

    /**
     * Extrae teléfonos usando múltiples patrones mejorados
     * Busca: enlaces tel:, patrones de clase, y el número de emergencia 092
     */
    private static void extractPhones(String html) {
        boolean found = false;

        // Patrón 1: Enlaces tel:
        String pattern1 = "<a[^>]*href=\"tel:[^\"]*\"[^>]*>(.*?)</a>";
        Pattern p1 = Pattern.compile(pattern1, Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
        Matcher m1 = p1.matcher(html);
        while (m1.find()) {
            String text = m1.group(1).trim();
            if (!text.isEmpty() && text.length() > 2 && !text.equalsIgnoreCase("092")) {
                System.out.println("  - " + text);
                found = true;
            }
        }

        // Patrón 2: Número de emergencia 092 (patrón suelto)
        String pattern2 = "092";
        Pattern p2 = Pattern.compile(pattern2, Pattern.CASE_INSENSITIVE);
        Matcher m2 = p2.matcher(html);
        int count2 = 0;
        while (m2.find()) {
            count2++;
        }
        if (count2 > 0 && !found) {
            System.out.println("  - 092 (atención ciudadana)");
            found = true;
        }

        // Patrón 3: Clases comunes de teléfono
        String[] patronesClase = {
            "<span[^>]*class=[^\"]*[Pp]hone[^\"]*>(.*?)</span>",
            "<div[^>]*class=[^\"]*[Tt]el[^\"]*>(.*?)</div>",
            "<i[^>]*class=[^\"]*[Fa] [Ii]con[^\"]*>(.*?)</i>"
        };
        for (String pCl : patronesClase) {
            Pattern p3 = Pattern.compile(pCl, Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
            Matcher m3 = p3.matcher(html);
            while (m3.find()) {
                String text = m3.group(1).trim();
                if (!text.isEmpty() && text.length() > 2) {
                    System.out.println("  - " + text);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("  No se encontraron números de teléfono específicos");
        }
    }

    /**
     * Extrae correos electrónicos con patrones mejorados
     */
    private static void extractEmails(String html) {
        boolean found = false;

        // Patrón principal: enlaces mailto:
        Pattern p1 = Pattern.compile("<a[^>]*href=\"mailto:[^\"]*\"[^>]*>(.*?)</a>", Pattern.CASE_INSENSITIVE);
        Matcher m1 = p1.matcher(html);
        while (m1.find()) {
            String text = m1.group(1).trim();
            String href = m1.group(0);
            String email = href.replaceAll(".*mailto:", "").replaceAll("\".*", "").trim();
            if (!email.isEmpty() && !email.startsWith("@")) {
                System.out.println("  - " + email);
                found = true;
            }
        }

        // Patrón secundario: emails sueltos en texto (pattern@pattern)
        if (!found) {
            Pattern p2 = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}", Pattern.CASE_INSENSITIVE);
            Matcher m2 = p2.matcher(html);
            while (m2.find()) {
                String email = m2.group();
                if (!email.contains("://") && !email.contains("http")) {
                    System.out.println("  - " + email);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("  No se encontraron correos electrónicos");
        }
    }

    /**
     * Extrae direcciones con patrones más específicos
     */
    private static void extractAddresses(String html) {
        boolean found = false;

        // Patrón 1: Párrafos/divs con la palabra "Dirección"
        String pattern1 = "<(p|div)[^>]*>(.*?[Dd]irección(?: [Aa-z]+)*)</(p|div)>";
        Pattern p1 = Pattern.compile(pattern1, Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
        Matcher m1 = p1.matcher(html);
        while (m1.find()) {
            String text = m1.group(2).trim();
            if (!text.isEmpty() && text.length() > 5) {
                System.out.println("  - " + text);
                found = true;
            }
        }

        // Patrón 2: Direcciones completas con patrones de calle, ciudad, código postal
        String[] patronesDir = {
            "<span[^>]*class=[^\"]*[Aa]ddress[^\"]*>(.*?)</span>",
            "<div[^>]*>[^<]*C/ [A-Za-záéíóúñÁÉÍÓÚñ0-9]+[^<]*</div>",
            "<p[^>]*>[^<]*[Pp]as[^<]*</p>"
        };
        for (String pDir : patronesDir) {
            Pattern p3 = Pattern.compile(pDir, Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
            Matcher m3 = p3.matcher(html);
            while (m3.find()) {
                String text = m3.group(1) != null ? m3.group(1) : m3.group(0);
                if (text != null && !text.trim().isEmpty() && text.trim().length() > 5) {
                    System.out.println("  - " + text.trim().replaceAll("<[^>]*>", ""));
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("  No se encontraron direcciones específicas");
        }
    }
}