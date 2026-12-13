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

---

## Aviso legal

- **Carácter no oficial:** Este proyecto es una iniciativa ciudadana e informativa, sin vinculación con la administración, organismo o empresa cuyos datos se recopilan. No es un canal oficial de atención ni de tramitación.
- **Veracidad y actualización:** Los datos proceden de fuentes públicas y oficiales cuando así se indica, pero pueden contener errores o quedar desactualizados sin previo aviso. Verifica siempre la información en la fuente oficial antes de cualquier uso oficial o relevante.
- **Datos personales:** Solo se incluyen datos de contacto públicos (cargos, teléfonos de centralita/servicios y webs institucionales). Si eres una persona afectada y quieres solicitar la corrección, actualización o eliminación de tus datos, abre un *issue* en este repositorio o contacta con la persona titular del proyecto. El tratamiento se realiza conforme al Reglamento (UE) 2016/679 (RGPD) y la Ley Orgánica 3/2018 (LOPDGDD).
- **Propiedad intelectual y reutilización:** El código se distribuye bajo la licencia indicada en `LICENSE`, si existe. Los datos y contenidos de terceros pertenecen a sus respectivos titulares y deben reutilizarse respetando las condiciones publicadas por cada fuente (por ejemplo, términos de *open data* o licencia ODbL cuando proceda).
- **Responsabilidad:** La persona autora no responde del uso que se haga de la información ni de los daños derivados de decisiones tomadas basándose en ella, ni de los contenidos de los sitios enlazados. El uso de este proyecto implica aceptar este aviso.
- **Emergencias y envío de currículums:** No utilices los teléfonos, correos electrónicos ni direcciones de este directorio para casos de emergencia ni para enviar tu currículum al departamento de recursos humanos de ningún organismo o empresa. En caso de emergencia llama al 112 o contacta directamente con el servicio oficial correspondiente, y para enviar tu currículum utiliza únicamente los canales oficiales de empleo de cada organismo o empresa. Este proyecto es solo un directorio informativo y no es un canal oficial de atención, tramitación ni selección de personal.

<!-- email-linkedin-v1.1.0 -->
## Búsqueda por correo y LinkedIn (v1.1.0, 2026-12-13)

Todas las bases de datos de esta serie aceptan búsqueda por correo electrónico y por cuenta de LinkedIn. Herramienta común sin dependencias:

```bash
python3 buscar_contactos.py --email texto
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` indica el estado de cada correo (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contiene la página corporativa verificada cuando existe. Detalle por repositorio: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
