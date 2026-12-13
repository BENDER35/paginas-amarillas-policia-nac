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

---

## Avisu llegal

- **Carácter non oficial:** Esti proyeutu ye una iniciativa ciudadana ya informativa, ensin vinculación cola alministración, organismu o empresa de la que se recueyen los datos. Nun ye un canal oficial d'atención nin de tramitación.
- **Veracidá y actualización:** Los datos vienen de fontes públiques y oficiales cuando asina s'indica, pero pueden contener fallos o quedar desactualizaos ensin preavisu. Verifica siempre la información na fonte oficial enantes de cualquier usu oficial o relevante.
- **Datos personales:** Solo s'inclúin datos de contautu públicos (cargos, teléfonos de centralina/servicios y webs institucionales). Si yes una persona afeutada y quies solicitar la correición, actualización o eliminación de los tos datos, abre un *issue* nesti repositoriu o contauta cola persona titular del proyeutu. El tratamientu realízase conforme al Reglamentu (UE) 2016/679 (RGPD) y la Llei Orgánica 3/2018 (LOPDGDD).
- **Propiedá intelectual y reutilización:** El códigu distribúise baxo la llicencia indicada en `LICENSE`, si esiste. Los datos y conteníos de terceros pertenecen a los sos correspondientes titulares y tienen que reutilizase respetando les condiciones publicaes por cada fonte (por exemplu, términos d'*open data* o llicencia ODbL cuando proceda).
- **Responsabilidá:** La persona autora nun responde del usu que se faiga de la información nin de los daños derivaos de decisiones tomaes basándose nella, nin de los conteníos de los sitios enllazaos. L'usu d'esti proyeutu implica aceptar esti avisu.
- **Emerxencies y unviu de currículums:** Nun uses los teléfonos, correos electrónicos nin direiciones d'esti direutoriu pa casos d'emerxencia nin pa unviar el tos currículum al departamentu de recursos humanos de nengún organismu nin empresa. Nuna emerxencia llama al 112 o contauta direutamente col serviciu oficial correspondiente, y pa unviar el tos currículum usa namái los canales oficiales d'emplegu de cada organismu o empresa. Esti proyeutu ye namái un direutoriu informativu y nun ye un canal oficial d'atención, tramitación nin selección de personal.

<!-- email-linkedin-v1.1.0 -->
## Busca por corréu electrónicu y LinkedIn (v1.1.0, 2026-12-13)

Toles les bases de datos d'esta serie acepten busca por corréu electrónicu y por cuenta de LinkedIn. Ferramienta común ensin dependencies:

```bash
python3 buscar_contactos.py --email testu
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` amuesa l'estáu de cada corréu (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contién la páxina corporativa verificada cuando esiste. Detalle por repositoriu: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
