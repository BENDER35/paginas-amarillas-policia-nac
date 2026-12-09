using System;
using System.Net.Http;
using System.Text.RegularExpressions;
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

                // Extraer teléfonos (patrones mejorados)
                Console.WriteLine("Teléfonos de contacto:");
                ExtractPhones(doc);

                // Extraer correos electrónicos
                Console.WriteLine("\nCorreos electrónicos:");
                ExtractEmails(doc);

                // Extraer direcciones
                Console.WriteLine("\nDirecciones:");
                ExtractAddresses(doc);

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

    static void ExtractPhones(HtmlDocument doc)
    {
        bool found = false;

        // Patrón 1: Enlaces tel:
        var phoneNodes = doc.DocumentNode.SelectNodes("//a[@href]")
            ?.Where(n => n.GetAttributeValue("href", "").StartsWith("tel:"))
            .Select(n => n.GetAttributeValue("href", "").Replace("tel:", "").Trim())
            .Where(t => !string.IsNullOrEmpty(t) && t.Length > 2);

        if (phoneNodes != null)
        {
            foreach (var phone in phoneNodes)
            {
                Console.WriteLine($"  - {phone}");
                found = true;
            }
        }

        // Si no hay tel:, buscar 092 en el contenido
        if (!found)
        {
            var titleLower = doc.DocumentNode.InnerText.ToLowerInvariant();
            if (titleLower.Contains("092"))
            {
                Console.WriteLine("  - 092 (atención ciudadana)");
                found = true;
            }
        }

        // Patrón 2: Clases comunes de teléfono
        if (!found)
        {
            var phoneClassNodes = doc.DocumentNode.SelectNodes("//span[contains(@class, 'phone')] | //div[contains(@class, 'phone')]");
            if (phoneClassNodes != null)
            {
                foreach (var node in phoneClassNodes)
                {
                    var text = node.InnerText.Trim();
                    if (!string.IsNullOrEmpty(text) && text.Length > 2)
                    {
                        Console.WriteLine($"  - {text}");
                        found = true;
                    }
                }
            }
        }

        if (!found)
        {
            Console.WriteLine("  No se encontraron números de teléfono específicos");
        }
    }

    static void ExtractEmails(HtmlDocument doc)
    {
        bool found = false;

        // Patrón 1: Enlaces mailto:
        var emailNodes = doc.DocumentNode.SelectNodes("//a[@href]")
            ?.Where(n => n.GetAttributeValue("href", "").StartsWith("mailto:"))
            .Select(n => n.GetAttributeValue("href", "").Replace("mailto:", "").Trim())
            .Where(e => !string.IsNullOrEmpty(e));

        if (emailNodes != null)
        {
            foreach (var email in emailNodes)
            {
                Console.WriteLine($"  - {email}");
                found = true;
            }
        }

        // Patrón 2: Emails en texto suelto
        if (!found)
        {
            var emailRegex = @"[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}";
            var matches = Regex.Matches(doc.DocumentNode.InnerText, emailRegex);
            if (matches.Count > 0)
            {
                for (int i = 0; i < Math.Min(matches.Count, 5); i++)
                {
                    var email = matches[i].ToString();
                    Console.WriteLine($"  - {email}");
                }
                found = true;
            }
        }

        if (!found)
        {
            Console.WriteLine("  No se encontraron correos electrónicos");
        }
    }

    static void ExtractAddresses(HtmlDocument doc)
    {
        bool found = false;

        // Buscar nodos que contengan "Dirección" en su texto
        var addressNodes = doc.DocumentNode.SelectNodes("//p | //div")
            ?.Where(n => n.InnerText.Contains("dirección", StringComparison.OrdinalIgnoreCase) ||
                         n.InnerText.Contains("direcciones", StringComparison.OrdinalIgnoreCase));

        if (addressNodes != null)
        {
            foreach (var node in addressNodes)
            {
                var text = node.InnerText.Trim();
                if (!string.IsNullOrEmpty(text) && text.Length > 5)
                {
                    // Limpiar HTML tags
                    var cleanText = Regex.Replace(text, "<[^>]+>", "");
                    Console.WriteLine($"  - {cleanText.Trim()}");
                    found = true;
                }
            }
        }

        // Si no se encontraron, buscar por patrón de dirección completa
        if (!found)
        {
            // Patrón de dirección: calle, número, ciudad, CP
            var dirRegex = @"(?:Calle|C|Avda|Av|Plaza|Pl|Urbanización|Urban)[^\n]{10,200}";
            var matches = Regex.Matches(doc.DocumentNode.InnerText, dirRegex);
            if (matches.Count > 0)
            {
                for (int i = 0; i < Math.Min(matches.Count, 3); i++)
                {
                    Console.WriteLine($"  - {matches[i].ToString().Trim()}");
                }
                found = true;
            }
        }

        if (!found)
        {
            Console.WriteLine("  No se encontraron direcciones específicas");
        }
    }
}