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