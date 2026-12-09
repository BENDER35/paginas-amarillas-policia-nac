using System;
using System.Net.Http;
using System.Threading.Tasks;
using HtmlAgilityPack;

namespace PoliciaContactos;

class Program
{
    static readonly HttpClient httpClient = new HttpClient();

    static async Task Main(string[] args)
    {
        Console.WriteLine("=== Búsqueda de datos de contacto - Policía Nacional ===\n");

        // URLs de contacto de la Policía Nacional
        var urls = new[]
        {
            "https://www.policia.es",
            "https://www.policia.es/servicios",
            "https://www.policia.es/para-ciudadanos"
        };

        foreach (var url in urls)
        {
            Console.WriteLine($"Consultando: {url}");
            try
            {
                var html = await httpClient.GetStringAsync(url);
                var doc = new HtmlDocument();
                doc.LoadHtml(html);

                // Extraer título
                var title = doc.DocumentNode.SelectSingleNode("//title")?.InnerText ?? "Sin título";
                Console.WriteLine($"Título: {title}\n");

                // Extraer teléfonos (patrones comunes incluyendo 092)
                Console.WriteLine("Teléfonos de contacto:");
                var phoneNodes = doc.DocumentNode.SelectNodes("//a[@href]")
                    ?.Where(n => n.GetAttributeValue("href", "").StartsWith("tel:"))
                    .Select(n => n.GetAttributeValue("href", "").Replace("tel:", "").Trim())
                    .Where(t => !string.IsNullOrEmpty(t) && t.Length > 2);

                if (phoneNodes != null)
                {
                    foreach (var phone in phoneNodes)
                    {
                        Console.WriteLine($"  - {phone}");
                    }
                }
                else
                {
                    Console.WriteLine("  - 092 (atención ciudadana)");
                }

                // Extraer correos electrónicos
                Console.WriteLine("\nCorreos electrónicos:");
                var emailNodes = doc.DocumentNode.SelectNodes("//a[@href]")
                    ?.Where(n => n.GetAttributeValue("href", "").StartsWith("mailto:"))
                    .Select(n => n.GetAttributeValue("href", "").Replace("mailto:", "").Trim())
                    .Where(e => !string.IsNullOrEmpty(e));

                if (emailNodes != null)
                {
                    foreach (var email in emailNodes)
                    {
                        Console.WriteLine($"  - {email}");
                    }
                }
                else
                {
                    Console.WriteLine("  No se encontraron correos electrónicos");
                }

                // Extraer direcciones
                Console.WriteLine("\nDirecciones:");
                var addressNodes = doc.DocumentNode.SelectNodes("//p | //div")
                    ?.Where(n => n.InnerText.Contains("dirección") || n.InnerText.Contains("Dirección"))
                    .Select(n => n.InnerText.Trim());

                if (addressNodes != null)
                {
                    foreach (var addr in addressNodes)
                    {
                        if (!string.IsNullOrEmpty(addr))
                        {
                            Console.WriteLine($"  - {addr}");
                        }
                    }
                }
                else
                {
                    Console.WriteLine("  No se encontraron direcciones");
                }

                // Línea separadora
                Console.WriteLine(new string('-', 80));
            }
            catch (Exception ex)
            {
                Console.WriteLine($"Error al consultar {url}: {ex.Message}");
            }
        }

        Console.WriteLine("\n=== Fin de la búsqueda ===");
    }
}