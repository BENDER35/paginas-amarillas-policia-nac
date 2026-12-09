# Búsqueda de Datos de Contacto - Policía Nacional

## Descripción
Script que permite buscar y extraer información de contacto y personas de referencia de la Policía Nacional. Disponible en dos versiones:

### Versión Windows (.NET)
- Ejecutable en framework .NET 8
- Utiliza HtmlAgilityPack para el parsing de HTML
- Consulta múltiples páginas de contacto oficiales

### Versión Linux (Java)
- Ejecutable en cualquier sistema con Java instalado
- Utiliza conexiones HTTP directas y expresiones regulares
- Compatible con distribuciones Linux estándar

## Requisitos Previos

### Para Windows (.NET)
- .NET 8 Runtime o SDK instalado
- Opposición: `dotnet run` o ejecutar el archivo compilado

### Para Linux (Java)
- Java 17 o superior instalado
- Opposición: `javac PoliciaContactos.java && java PoliciaContactos`

## Uso

### Versión .NET (Windows)
```bash
cd dotnet
dotnet run
```

O ejecutar el archivo publicado directamente.

### Versión Java (Linux)
```bash
cd java
javac PoliciaContactos.java
java PoliciaContactos
```

## Funcionalidades
- Extrae teléfonos de contacto de las páginas oficiales
- Obtiene direcciones electrónicas de contacto
- Extrae títulos y metadatos de las páginas consultadas
- Muestra información estructurada en consola

## Límites
- Los scripts consultan páginas web públicas
- La disponibilidad de datos depende de la estructura de las páginas web
- Se recomienda respetar los términos de uso de la Policía Nacional