# Guía Didáctica: Búsqueda de Datos de Contacto - Policía Nacional

## Objetivo
Esta guía explica cómo utilizar los scripts proporcionados para buscar datos de contacto y personas de referencia de la Policía Nacional en sistemas Windows y Linux.

## Estructura del Proyecto

```
/paginas_amarillas_policia_nac/
├── README.md              # Información general
├── dotnet/                # Versión .NET para Windows
│   ├── PoliciaContactos.csproj
│   └── Program.cs
└── java/                  # Versión Java para Linux
    └── PoliciaContactos.java
├── locale/                # Guías en diferentes idiomas
│   ├── es/               # Español
│   ├── en/               # Inglés
│   ├── eu/               # Euskera
│   └── ast/              # Asturiano (Bable)
└── docs/                  # Documentación adicional
```

## Instrucciones Paso a Paso

### Para Windows (.NET)

1. **Instalar .NET 8**
   - Descargar e instalar .NET 8 Runtime desde https://dotnet.microsoft.com/download/dotnet/8
   - Verificar instalación: `dotnet --version`

2. **Ejecutar el script**
   ```bash
   cd dotnet
   dotnet run
   ```

3. **Compilar y crear ejecutable**
   ```bash
   dotnet publish -c Release -o ./publish
   ```
   Ejecutar después: `.\publish\PoliciaContactos`

### Para Linux (Java)

1. **Instalar Java**
   - Tener Java 17 o superior instalado
   - Verificar: `java --version`

2. **Compilar el script**
   ```bash
   cd java
   javac PoliciaContactos.java
   ```

3. **Ejecutar**
   ```bash
   java PoliciaContactos
   ```

## Cómo Funciona el Script

### Búsqueda de Contacto
El script consulta tres páginas oficiales de la Policía Nacional:
1. Página de contacto general
2. Localizador de sucursales/estaciones
3. Teléfono de atención al ciudadano

### Extracción de Datos
- **Teléfonos**: Busca enlaces `tel:` y patrones de clase relacionados
- **Emails**: Extrae enlaces `mailto:` 
- **Direcciones**: Busca divs/párrafos con clase 'address'
- **Título**: Extrae el contenido del tag `<title>`

### Manejo de Errores
- Si una página no responde, el script pasa a la siguiente
- Muestra mensajes descriptivos en caso de error
- No recopila datos personales, solo información pública

## Personalización

### Modificar URLs
Para añadir nuevas páginas de contacto, editar el archivo correspondiente:
- .NET: Modificar el array `urls` en `Program.cs`
- Java: Modificar el array `urls` en `PoliciaContactos.java`

### Añadir Nuevos Patrones de Extracción
Los scripts incluyen patrones comunes, pero puedes añadir más en las funciones de extracción si la estructura de la web cambia.

## Consideraciones Éticas y Legales

1. **Uso público**: Los scripts solo consultan información públicamente disponible
2. **Respetar términos**: Cumplir con los términos de uso de la web de la Policía Nacional
3. **Frecuencia**: No hacer ejecuciones demasiado frecuentes para evitar sobrecargar los servidores
4. **Privacidad**: No almacenar ni difundir datos personales encontrados

## Soporte

Si tienes problemas:
- Verifica que cumplas los requisitos previos
- Revisa los mensajes de error en consola
- Comprueba la conectividad de red
- Consulta los READMEs en tu idioma preferido