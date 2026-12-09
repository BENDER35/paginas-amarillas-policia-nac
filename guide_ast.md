# Didáctica Guía: Búsqueda de Datos de Contacto - Policía Nacional

## Objetivu
Esta guía explicar cómo usar los scripts proporcionados pa buscar datos de contacto y persones de referencia de la Policía Nacional en sistemas Windows y Linux.

## Estructura del Proyecto

```
/paginas_amarillas_policia_nac/
├── README.md              # Información general
├── dotnet/                # Versión .NET pa Windows
│   ├── PoliciaContactos.csproj
│   └── Program.cs
├── java/                  # Versión Linux Java
│   └── PoliciaContactos.java
├── locale/                # Gidas en distintos idiomas
│   ├── es/               # Español
│   ├── en/               # Inglés
│   ├── eu/               # Euskera
│   └── ast/              # Bable (Asturianu)
└── docs/                  # Gida additional
```

## Gutines Etsacientes

### Pa Windows (.NET)

1. **Instalar .NET 8**
   - .NET 8 Runtime descargar e instalar https://dotnet.microsoft.com/download/dotnet/8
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
   Executar después: `.\publish\PoliciaContactos`

### Pa Linux (Java)

1. **Instalar Java**
   - Java 17 o superior instaláu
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

## Como Funciona el Script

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
- Solo datos públicamente disponibles

## Personalización

### Modificar URLs
Pa añadir nuevas páginas de contacto, editar el fitxer correspondencia:
- .NET: Modificar el array `urls` en `Program.cs`
- Java: Modificar el array `urls` en `PoliciaContactos.java`

### Añadir Nuevos Patrones de Extracción
Los scripts incluten patrones comunes, pero puedes añadir más en les funciones de extraición si la estructura de la web cambia.

## Consideraciones Éticas y Lexales

1. **Uso Público**: Los scripts solo consulten información públicamente disponible
2. **Respetar Térmulos**: Cumplir con los términos de usages de la Policía Nacional
3. **Frecuencia**: Execuciones muy frecuentes evitar pa evitar sobrecargar servidores
4. **Privacidad**: Dat personales almacenar o difutar non

## Soporte

Si tien problemas:
- Verify que cumples los requisitos previos
- Revisa los mensajes de error en consola
- Comprueba la conectividad de red
- Consulta los READMEs en llayu idioma preferente