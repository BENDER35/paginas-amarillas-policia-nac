# Búsqueda de Datos de Contacto - Policía Nacional

## Descripción
Script pa buscar y extraer información de contacto y persones de referencia de la Policía Nacional. Haiyen dues versions:

### Versión Windows (.NET)
- Executable en framework .NET 8
- Usa HtmlAgilityPack pa parsing de HTML
- Consulta multiples paxes de contatto oficials

### Versión Linux (Java)
- Executable en cualquier sistema con Java instaláu
- Usa conexiones HTTP directes y rexenes regulares
- Compatible con distribuciones Linux estandar

## Requisitos Prévios

### Pa Windows (.NET)
- .NET 8 Runtime o SDK instaláu
- Executar: `dotnet run` o el fitxer compiláu

### Pa Linux (Java)
- Java 17 o superior instaláu
- Compilar y ejecutar: `javac PoliciaContactos.java && java PoliciaContactos`

## Uso

### Versión .NET (Windows)
```bash
cd dotnet
dotnet run
```

O ejecutar el fitxer published direutu.

### Versión Java (Linux)
```bash
cd java
javac PoliciaContactos.java
java PoliciaContactos
```

## Funcionalidaes
- Extrae números de teléfono de contactu de les plates oficiales
- Obtén direes electróniques de contactu
- Extrae títulos y metadatos de les plates consultes
- Muestra información estructurada na consola

## Limitaciones
- Los scripts consulten plates web públiques
- La disponibilidat de datos depende de la estructura de les plates web
- Conviene respetar los términos de usages de la Policía Nacional