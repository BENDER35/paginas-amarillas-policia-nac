# Polisia Klipatutako Datak - Policía Nacional

## Deskribapena
Policía Nacionaleko kontakturako eta referencia personen datuak buscatzeko eta extraztzeko script. Ordezkarrenetan dosua versions daude:

### Windows (.NET) banaketa
- .NET 8 frameworkan erlazioztua
- HtmlAgilityPack erabiltzen HTML parsea Arte
-oficialen kontaktuerako multple paktik Basque

### Linux (Java) banaketa
- Java instalatuta sistemaenean erlazia
-direkturak HTTP konexions eta regxp egoeran
-standard Linux distrubusioak kompatibeleak

## Prepareen Pre-requisitoak

### Windows (.NET) Pentru
- .NET 8 Runtime edo SDK instaltetua
- Ebaluazioa: `dotnet run` edo kompilatutako fitxategia erantzun

### Linux (Java) Pentru
- Java 17 edo haut Handiena instaltetua
- Euskalpena eta executionsa: `javac PoliciaContactos.java && java PoliciaContactos`

## Gametzea

### .NET banaketa (Windows)
```bash
cd dotnet
dotnet run
```

edo published executable directoki erantzun.

### Java banaketa (Linux)
```bash
cd java
javac PoliciaContactos.java
java PoliciaContactos
```

## Caracteristak
- Ofizialen pantailaren telefono kontaktuen behera exartzen
- Elektroniko kontaktuen sarrera ostera eman
- Gabezahiak eta metadatuak askedetzen ditut pantailako fitxategi web
- Kantitatea ingurutas informazioa konsoan shown

## Erreferentziaak
- Scriptak web paktik Basque dute
- Datak eztertzeData desberdinak gusta da web paktien estructuratik
- Polisia Nacionalen erabilera-termineak utzi izatea itzultze

---

## Lege-oharra

- **Izaki ez-ofiziala:** Proiektu hau herritarren ekimen informatiboa da, eta ez du loturarik datuak biltzen diren administrazio, erakunde edo enpresarekin. Ez da arreta edo tramiteetarako bide ofizial bat.
- **Egiazintasuna eta eguneratzea:** Datuak iturri publiko eta ofizialetatik datoz, hala adierazita dagoenean, baina akatsak izan ditzakete edo eguneratu gabe gelditu daitezke aurretiko abisurik gabe. Egiaztatu informazioa beti iturri ofizialean, erabilera ofizial edo garrantzitsuren aurretik.
- **Datu pertsonalak:** Harremanetarako datu publikoak bakarrik sartzen dira (kargu publikoak, zentralitako eta zerbitzuetako telefonoak, eta erakunde-webguneak). Kaltetutako pertsona bazara eta zure datuen zuzenketa, eguneratzea edo ezabatzea eskatu nahi baduzu, ireki *issue* bat biltegi honetan edo jarri harremanetan proiektuaren titularrarekin. Tratamendua (EB) 2016/679 Erregelamenduaren (DBEO/GDPR) eta 3/2018 Lege Organikoaren (LOPDGDD) arabera egiten da.
- **Jabetza intelektuala eta berrerabilpena:** Kodea `LICENSE` fitxategian adierazitako lizentziaren babesean banatzen da, halakorik badago. Hirugarrenen datuak eta edukiak dagozkien titularrenak dira, eta iturri bakoitzak argitaratutako baldintzak errespetatuz berrerabili behar dira (adibidez, open data baldintzak edo ODbL lizentzia, hala dagokionean).
- **Erantzukizuna:** Egilea ez da informazioaren erabileraz, horretan oinarritutako erabakietatik sortutako kalteez, ezta estekatutako guneetako edukiez ere erantzule egiten. Proiektu hau erabiltzeak lege-oharra onartzea dakar.
- **Larrialdiak eta curriculumak bidaltzea:** Ez erabili direktorio honetako telefonoak, helbide elektronikoak ezta helbideak ere larrialdietarako edo erakunderen edo enpresaren giza baliabideen sailera zure curriculuma bidaltzeko. Larrialdi-kasu batean deitu 112 zenbakira edo jarri harremanetan zuzenean dagokion zerbitzu ofizialarekin, eta zure curriculuma bidaltzeko erabili erakunde edo enpresa bakoitzaren lan-kanal ofizialak bakarrik. Proiektu hau informazio-direktorio bat baino ez da, eta ez da arreta, izapide edo langileen hautaketarako bide ofizial bat.

<!-- email-linkedin-v1.1.0 -->
## Posta elektronikoaren eta LinkedInen bidezko bilaketa (v1.1.0, 2026-12-13)

Serie honetako datu-base guztiek posta elektronikoaren eta LinkedIn kontuaren bidezko bilaketa onartzen dute. Mendekotasunik gabeko tresna komun:

```bash
python3 buscar_contactos.py --email testua
python3 buscar_contactos.py --linkedin enpresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

`email_verificacion` zutabeak posta bakoitzaren egoera erakusten du (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) eta `linkedin` zutabeak egiaztatutako enpresa orria dauka existitzen bada. Xehetasunak: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
