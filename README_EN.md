# Contact Data Search - Policía Nacional

## Description
Script to search and extract contact information and reference persons from the Policía Nacional. Available in two versions:

### Windows (.NET) Version
- Runs on .NET 8 framework
- Uses HtmlAgilityPack for HTML parsing
- Queries multiple official contact pages

### Linux (Java) Version
- Runs on any system with Java installed
- Uses direct HTTP connections and regular expressions
- Compatible with standard Linux distributions

## Prerequisites

### For Windows (.NET)
- .NET 8 Runtime or SDK installed
- Run: `dotnet run` or execute the compiled file

### For Linux (Java)
- Java 17 or higher installed
- Compile and run: `javac PoliciaContactos.java && java PoliciaContactos`

## Usage

### .NET Version (Windows)
```bash
cd dotnet
dotnet run
```

Or run the published executable directly.

### Java Version (Linux)
```bash
cd java
javac PoliciaContactos.java
java PoliciaContactos
```

## Features
- Extracts contact phone numbers from official pages
- Obtains electronic contact addresses
- Extracts titles and metadata from queried pages
- Displays structured information in console

## Limits
- Scripts query public web pages
- Data availability depends on web page structure
- Recommend respecting Policía Nacional's terms of use