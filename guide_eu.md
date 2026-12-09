# Didaktik Gida: Polisia Klipatutako Datak - Policía Nacional

## Objektiboa
Horren gida azalduzke scripts erabiliz Policía Nacionaleko kontakturako eta referencia personen datuak buscatzeko Windows eta Linux sistema batean.

## Projekten Estruktura

```
/paginas_amarillas_policia_nac/
├── README.md              # Ogien informazioa
├── dotnet/                # .NET banaketa Windows-
│   ├── PoliciaContactos.csproj
│   └── Program.cs
├── java/                  # Java Linux banaketa-
│   └── PoliciaContactos.java
├── locale/                # Gidas hainbat hizkuntzaren
│   ├── es/               # Euskal
│   ├── en/               # Ingeles
│   ├── eu/               # Euskera
│   └── ast/              # Bable (Asturianu)
└── docs/                  # Gida additional
```

## Gutun Etsakietan

### Windows (.NET) Pentru

1. **Install .NET 8**
   - .NET 8 Runtime su online hurrengoa: https://dotnet.microsoft.com/download/dotnet/8
   - Instalazioa aztert: `dotnet --version`

2. **Ezkutuz Scripta**
   ```bash
   cd dotnet
   dotnet run
   ```

3. **Compila eta Executable Batu**
   ```bash
   dotnet publish -c Release -o ./publish
   ```
   ondoren jar: `.\publish\PoliciaContactos`

### Linux (Java) Pentru

1. **Install Java**
   - Java 17 edo handiena instalatuta egon behar duzu
   - Aztert: `java --version`

2. **Compila Scripta**
   ```bash
   cd java
   javac PoliciaContactos.java
   ```

3. **Ezkutuz**
   ```bash
   java PoliciaContactos
   ```

## nola Scripta Ezagun Zaitz

### Kontaktu Basque
Scripta tres Polizia Nacionalen ofizialen pantailak consultations:
1. Kontaktu paktika gehigarik sortzen
2. Sucursalako / estazioa lokaltzeko
3. Telefono oso al ciudadano

### Datuen Ekstrapolazioa
- **Telefonoak**: `tel:` lotura eta klase-sarak ahalbidetu
- **Emaitzak**: `mailto:` lotura ekstrapolatu
- **Direcciones**: 'address' klase duen divs/párrafak buscatu
- **Título**: `<title>` etiketaren kontentu ekstrapolatu

### Errozkideak Etinge
- Pantaila ez den edo bazterantz, scripta multzoa joan
- Deskribapen erregea konsoan shown
- Ostergarria datuak kulpina, publikoa onlyla

## Personalizazioa

### URLen Aldaketa
Bagideko kontaktuerak thematu nahi badu, eduki fitxategia ohikoa:
- .NET: `Program.cs` Programa `urls` array-a aldatu
- Java: `PoliciaContactos.java` `urls` array-a aldatu

### Eta Bai Emazpata Peixe
Scripts klases comunes includes, baina gehiegoki funtzioek extraskipate más klase web estructura bakoitzean.

## Etika eta Lege Etikak

1. **Gunak Publikoa**: Scriptak luzian altu gabeko informazioa kulpina
2. **Terminoak Utzi**: Policía Nacional website terms of use fulfill
3. **Frecuencia**: Servidorak overload ezazu ejecuciones frecuentak egiteko
4. **Privacidad**: Dat personales gorde edo desagravat ez

## Soportu

Problemaoak badauden:
- Prepareen pre-requisitoak aztertu
- Konsolatik error deskak ikasi
- Lotura konexioa aztertu
- Hizkuntza behenoketar ezkertutako README-ak ikasi