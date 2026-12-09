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

        // Si es redirect (301/302/303/307/308), intentar leer el contenido igualmente
        // o seguir el redirect manualmente un máximo de 1 vez
        if (responseCode == HttpURLConnection.HTTP_MOVED_TEMP || responseCode == HttpURLConnection.HTTP_MOVED_PERM || 
            responseCode == HttpURLConnection.HTTP_SEE_OTHER) {
            String location = conn.getHeaderField("Location");
            if (location != null) {
                // Intentar seguir un redirect una vez
                try {
                    URL redirectUrl = new URL(urlString + (urlString.contains("?") ? "&" : "?") + "redirect_from=" + responseCode);
                    // Reconectar con la URL de destino
                    URL urlRedirect = new URL(location);
                    HttpURLConnection conn2 = (HttpURLConnection) urlRedirect.openConnection();
                    conn2.setRequestMethod("GET");
                    conn2.setRequestProperty("User-Agent", USER_AGENT);
                    conn2.setInstanceFollowRedirects(true);
                    conn2.setConnectTimeout(10000);
                    conn2.setReadTimeout(10000);
                    conn2.connect();
                    responseCode = conn2.getResponseCode();
                    if (responseCode == HttpURLConnection.HTTP_OK) {
                        BufferedReader in2 = new BufferedReader(new InputStreamReader(conn2.getInputStream()));
                        StringBuilder response2 = new StringBuilder();
                        String inputLine2;
                        while ((inputLine2 = in2.readLine()) != null) {
                            response2.append(inputLine2);
                        }
                        in2.close();
                        conn2.disconnect();
                        return response2.toString();
                    }
                    conn2.disconnect();
                } catch (Exception e2) {
                    // No pudimos seguir el redirect, continuamos con el código actual
                }
            }
        }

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

    private static void extractPhones(String html) {
        // Patrones para teléfonos españoles - including emergency number 092
        String[] patterns = {
            "<a[^>]*href=\"tel:[^\"]*\"[^>]*>(.*?)</a>",
            "<span[^>]*class=[^\"]*phone[^\"]*>(.*?)</span>",
            "<div[^>]*class=[^\"]*contacto[^\"]*>(.*?)</div>",
            "092"  // Teléfono de atención ciudadana de la Policía Nacional
        };

        boolean found = false;
        for (String pattern : patterns) {
            Pattern p = Pattern.compile(pattern, Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
            Matcher m = p.matcher(html);
            while (m.find()) {
                String text = m.group(1).trim();
                if (!text.isEmpty() && text.length() > 2) {
                    System.out.println("  - " + text);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("  No se encontraron números de teléfono (092 para atención ciudadana)");
        }
    }

    private static void extractEmails(String html) {
        Pattern p = Pattern.compile("<a[^>]*href=\"mailto:[^\"]*\"[^>]*>(.*?)</a>", Pattern.CASE_INSENSITIVE);
        Matcher m = p.matcher(html);
        boolean found = false;
        while (m.find()) {
            String text = m.group(1).trim();
            String href = m.group(0);
            String email = href.replaceAll(".*mailto:", "").replaceAll("\".*", "").trim();
            if (!email.isEmpty()) {
                System.out.println("  - " + email);
                found = true;
            }
        }
        if (!found) {
            System.out.println("  No se encontraron correos electrónicos");
        }
    }

    private static void extractAddresses(String html) {
        // Busca direcciones en el contenido de la página
        Pattern p = Pattern.compile("<p[^>]*>(.*?Dirección.*?)</p>|<div[^>]*>(.*?Dirección.*?)</div>", Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
        Matcher m = p.matcher(html);
        boolean found = false;
        while (m.find()) {
            String text = "";
            if (m.group(1) != null) text = m.group(1);
            if (m.group(2) != null) text = m.group(2);
            if (text != null && !text.trim().isEmpty()) {
                System.out.println("  - " + text.trim());
                found = true;
            }
        }
        if (!found) {
            System.out.println("  No se encontraron direcciones específicas");
        }
    }
}