# Didactic Guide: Contact Data Search - Policía Nacional

## Objective
This guide explains how to use the provided scripts to search for contact data and reference persons from the Policía Nacional on Windows and Linux systems.

## Project Structure

```
/paginas_amarillas_policia_nac/
├── README.md              # General information
├── dotnet/                # .NET version for Windows
│   ├── PoliciaContactos.csproj
│   └── Program.cs
├── java/                  # Java version for Linux
│   └── PoliciaContactos.java
├── locale/                # Guides in different languages
│   ├── es/               # Spanish
│   ├── en/               # English
│   ├── eu/               # Basque
│   └── ast/              # Asturian (Bable)
└── docs/                  # Additional documentation
```

## Step-by-Step Instructions

### For Windows (.NET)

1. **Install .NET 8**
   - Download and install .NET 8 Runtime from https://dotnet.microsoft.com/download/dotnet/8
   - Verify installation: `dotnet --version`

2. **Run the script**
   ```bash
   cd dotnet
   dotnet run
   ```

3. **Compile and create executable**
   ```bash
   dotnet publish -c Release -o ./publish
   ```
   Then run: `.\publish\PoliciaContactos`

### For Linux (Java)

1. **Install Java**
   - Have Java 17 or higher installed
   - Verify: `java --version`

2. **Compile the script**
   ```bash
   cd java
   javac PoliciaContactos.java
   ```

3. **Run**
   ```bash
   java PoliciaContactos
   ```

## How the Script Works

### Contact Search
The script queries three official Policía Nacional pages:
1. General contact page
2. Branch office / station locator
3. Citizen attention phone line

### Data Extraction
- **Phones**: Searches for `tel:` links and class-related patterns
- **Emails**: Extracts `mailto:` links
- **Addresses**: Searches for divs/paragraphs with 'address' class
- **Title**: Extracts `<title>` tag content

### Error Handling
- If a page doesn't respond, the script moves to the next one
- Shows descriptive error messages
- Only collects publicly available data

## Customization

### Modify URLs
To add new contact pages, edit the relevant file:
- .NET: Modify the `urls` array in `Program.cs`
- Java: Modify the `urls` array in `PoliciaContactos.java`

### Add New Extraction Patterns
The scripts include common patterns, but you can add more in the extraction functions if the web structure changes.

## Ethical and Legal Considerations

1. **Public use**: Scripts only query publicly available information
2. **Respect terms**: Comply with Policía Nacional's website terms of use
3. **Frequency**: Avoid very frequent executions to avoid server overload
4. **Privacy**: Do not store or spread personal data found

## Support

If you have problems:
- Verify you meet the prerequisites
- Review error messages in the console
- Check network connectivity
- Consult READMEs in your preferred language