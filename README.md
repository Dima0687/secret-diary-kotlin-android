<div align="center">

# Secret Diary

</div>

---

<div align="center">
  <img src="./images/secret_diary_login.png" width="280px">
</div>

---

<br>

<details>
<summary>Deutsch</summary>

## 📖 Über das Projekt

Auch dieses Projekt zeigt zwei Entwicklungsstufen: eine einfache Ausgangsversion und ein deutlich weiterentwickeltes Redesign.

### Phase 1: Die ursprüngliche Version (Hyperskill)

Ausgangspunkt war eine Aufgabe von **Hyperskill**: eine kleine Tagebuch-App mit einem fest hinterlegten PIN (`"1234"`), nach dessen Eingabe man auf eine zweite Activity gelangt, in der sich Text eintragen und wieder rückgängig machen lässt.
* **Umsetzung:** Klassisches Android-Setup mit XML-Layouts und `ViewBinding`, zwei Activities (`LoginActivity`, `MainActivity`), Speicherung des kompletten Tagebuchtexts als ein einziger String in `SharedPreferences`.
* **Ergebnis:** Alle Einträge landen untereinander in einem einzigen Textfeld, nur der jeweils letzte Eintrag lässt sich per "Undo" wieder entfernen. Einträge lassen sich weder einzeln bearbeiten noch gezielt löschen.

### Phase 2: Das moderne Redesign

Aus dieser einfachen Basis ist eine App geworden, die sich funktional und optisch deutlich weiterentwickelt hat:
* **Komplett neues UI mit Jetpack Compose:** Beide Bildschirme sind vollständig als Compose-Screens (`LoginScreen`, `DiaryScreen`) umgesetzt, inklusive eigenem Material-3-Farbschema.
* **Echte PIN-Verwaltung statt Hardcoding:** Beim ersten Start wird ein eigener PIN vergeben und zur Bestätigung ein zweites Mal eingegeben; danach dient derselbe PIN als Login. Der `LoginScreen` verwaltet dafür sauber die drei Zustände Erstellen, Bestätigen und Eingeben.
* **Einträge als echte Liste:** Statt eines einzigen zusammengeklebten Textblocks ist jeder Tagebucheintrag jetzt ein eigenes Objekt (`DiaryEntry`) mit eigener ID, das einzeln über eine `DiaryCard` angezeigt, bearbeitet oder gelöscht werden kann - inklusive Sicherheitsabfrage per `AlertDialog` vor dem Löschen.
* **Eingabe über ein Bottom Sheet:** Neue Einträge schreiben und bestehende bearbeiten passiert jetzt in einem `ModalBottomSheet`, das sich von unten öffnet, statt in einem festen Eingabefeld auf dem Hauptbildschirm.
* **DataStore statt SharedPreferences:** Ich habe mich in diesem Projekt zum ersten Mal näher mit Jetpack **DataStore** beschäftigt und sowohl den PIN als auch die Liste der Einträge (als JSON serialisiert) darüber persistiert, statt wie vorher mit `SharedPreferences` zu arbeiten.
* **Rolle der KI:** Auch hier kam KI unterstützend zum Einsatz, etwa um Compose-spezifische Fragen zu klären oder Fehlermeldungen einzuordnen - zusätzlich habe ich mir beim Erstellen der Farbpalette für das Material-3-Theme Unterstützung geholt.

Beim Aufräumen des Repository-Codes bin ich außerdem intensiver über Kotlins `?.let`-Konstrukt gestolpert und habe erst dabei richtig verstanden, wie man damit Null-Checks kompakt und lesbar in einer Zeile abhandelt, anstatt jedes Mal ein explizites `if (x != null)` zu schreiben - zu sehen zum Beispiel bei der Anzeige des zu löschenden Eintrags oder der Fehlermeldung im Login-Screen.

---

## ✨ Features im Überblick

| Feature | Ursprüngliche Version | Modernes Redesign |
| :--- | :---: | :---: |
| **UI-Technologie** | Klassisches XML (`View`-System) | Jetpack Compose (Material 3) |
| **PIN** | Fest im Code hinterlegt | Selbst vergeben, mit Bestätigung |
| **Datenspeicherung** | `SharedPreferences` | Jetpack `DataStore` |
| **Einträge** | Ein zusammenhängender Textblock | Einzelne `DiaryEntry`-Objekte in einer Liste |
| **Bearbeiten** | Nicht möglich | Einzeln bearbeitbar über Bottom Sheet |
| **Löschen** | Nur letzter Eintrag per Undo | Beliebiger Eintrag, mit Bestätigungsdialog |
| **Eingabe neuer Einträge** | Festes Textfeld auf dem Hauptbildschirm | `ModalBottomSheet` |

---

## 🎬 Vorher & Nachher

Hier sieht man den Unterschied zwischen den beiden Versionen im direkten Vergleich.

### 1. Ursprünglicher Entwurf (XML-Layout)

<div align="center" width="75%">

  <img width="40%" src="./images/old_design.gif" />

  <video controls width="75%" src="https://github.com/user-attachments/assets/6c1c0995-a737-40fc-be80-85c0458597e6">
    Dein Browser unterstützt den Video-Tag nicht.
  </video>

</div>

---

### 2. Modernes Redesign (Jetpack Compose)

<div align="center" width="75%">

  <img width="40%" src="./images/modern_design.gif" />

  <video controls width="75%" src="https://github.com/user-attachments/assets/f82ed30c-8540-4f81-b455-fe9757d2ab3a">
    Dein Browser unterstützt den Video-Tag nicht.
  </video>

</div>

---

## 🛠️ Architektur & Technologien

- **Sprache:** [Kotlin](https://kotlinlang.org/)
- **UI (Redesign):** [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material 3)
- **UI (Ursprüngliche Version):** klassische XML-Layouts mit `ViewBinding`
- **Datenspeicherung:** Jetpack `DataStore` (Preferences), Einträge als JSON serialisiert
- **Architektur:** `ViewModel` + `StateFlow` (`DiaryViewModel`, `LoginViewModel`), Repository-Pattern (`DiaryRepository`)
- **Repository Link:** [https://github.com/Dima0687/secret-diary-kotlin-android](https://github.com/Dima0687/secret-diary-kotlin-android)

---

## 🚀 Installation & Nutzung mit Android Studio

### 1. Repository klonen
Öffne dein Terminal oder die Git-Bash und klone das Repository:
`git clone git@github.com:Dima0687/secret-diary-kotlin-android.git`

### 2. Projekt in Android Studio öffnen
1. Starte **Android Studio**.
2. Wähle **Open** und navigiere zum geklonten Projektordner.
3. Warte, bis Gradle das Projekt geladen hat.

### 3. App im Emulator oder auf einem physischen Gerät ausführen

**Emulator:**
1. Lege über den *Device Manager* ein Android Virtual Device (AVD) an oder starte ein vorhandenes.
2. Klicke in Android Studio auf den grünen **Run**-Button (oder `Shift + F10`).

**Physisches Gerät per USB:**
1. Aktiviere auf deinem Smartphone die **Entwickleroptionen** (Einstellungen → Über das Telefon → mehrfach auf die Build-Nummer tippen) und darin das **USB-Debugging**.
2. Verbinde das Gerät per USB-Kabel mit deinem Rechner und bestätige die Debugging-Anfrage auf dem Smartphone.
3. Wähle dein Gerät in Android Studio aus und klicke auf **Run**.

**Physisches Gerät per WLAN:**
1. Aktiviere in den Entwickleroptionen zusätzlich **Kabelloses Debugging (Wireless Debugging)**.
2. Tippe dort auf **Debugging über WLAN** - darin dann auf Gerät über einen QR-Code koppeln.
3. In Android Studio: Geräteauswahl öffnen → **Pair Devices Using Wi-Fi** → QR-Code scannen oder den Code manuell eingeben.
4. Stelle sicher, dass sich Rechner und Smartphone im selben WLAN befinden. Danach taucht das Gerät in Android Studio wie ein normal verbundenes Gerät auf, und du kannst wie gewohnt auf **Run** klicken.

### 4. APK-Datei erstellen
1. Navigiere im Menü auf **Build** → **Generate App Bundles or APKs** → **Generate APKs**.
2. Nach Abschluss des Build-Vorgangs erscheint unten rechts eine Benachrichtigung; klicke auf **locate**, um den Ordner mit der `app-debug.apk` zu öffnen.
3. Übertrage die APK auf dein Smartphone und installiere sie dort.

</details>

<details open>
<summary>English</summary>

## 📖 About the Project

This project also shows two stages of development: a simple starting version and a considerably more advanced redesign.

### Phase 1: The Original Version (Hyperskill)

The starting point was a **Hyperskill** exercise: a small diary app with a hardcoded PIN (`"1234"`), which, once entered correctly, leads to a second activity where text can be written and undone.
* **Setup:** Classic Android approach with XML layouts and `ViewBinding`, two activities (`LoginActivity`, `MainActivity`), and the entire diary text stored as a single string in `SharedPreferences`.
* **Result:** Every entry is appended into one continuous text field, and only the most recent entry can be removed again via "Undo". Individual entries can neither be edited nor deleted selectively.

### Phase 2: The Modern Redesign

From that simple base, the app grew significantly, both functionally and visually:
* **Fully rebuilt UI in Jetpack Compose:** Both screens are now implemented as Compose screens (`LoginScreen`, `DiaryScreen`), including a custom Material 3 color scheme.
* **Real PIN management instead of hardcoding:** On first launch, users set their own PIN and confirm it a second time; afterwards, that same PIN is used to log in. The `LoginScreen` cleanly handles the three states of creating, confirming, and entering the PIN.
* **Entries as an actual list:** Instead of one large block of concatenated text, every diary entry is now its own object (`DiaryEntry`) with its own ID, displayed individually via a `DiaryCard` and editable or deletable on its own - including a confirmation `AlertDialog` before deleting.
* **Input via a bottom sheet:** Writing new entries and editing existing ones now happens in a `ModalBottomSheet` that slides up from the bottom, instead of a fixed input field on the main screen.
* **DataStore instead of SharedPreferences:** In this project I took a closer look at Jetpack **DataStore** for the first time and used it to persist both the PIN and the list of entries (serialized as JSON), rather than relying on `SharedPreferences` as before.
* **Role of AI:** Here too, AI was used in a supporting role, for example to clarify Compose-specific questions or make sense of error messages - it also helped when putting together the color palette for the Material 3 theme.

While tidying up the codebase, I also spent more time with Kotlin's `?.let` construct and really understood, for the first time, how it lets you handle a null check compactly and readably in a single expression instead of writing an explicit `if (x != null)` every time - visible for example when displaying the entry to be deleted or the error message on the login screen.

---

## ✨ Features Overview

| Feature | Original Version | Modern Redesign |
| :--- | :---: | :---: |
| **UI Technology** | Classic XML (`View` system) | Jetpack Compose (Material 3) |
| **PIN** | Hardcoded in the source | User-defined, with confirmation |
| **Data Storage** | `SharedPreferences` | Jetpack `DataStore` |
| **Entries** | One continuous text block | Individual `DiaryEntry` objects in a list |
| **Editing** | Not possible | Editable individually via bottom sheet |
| **Deleting** | Only the last entry, via Undo | Any entry, with confirmation dialog |
| **Adding New Entries** | Fixed text field on the main screen | `ModalBottomSheet` |

---

## 🎬 Before & After

Here's a direct comparison of the two versions.

### 1. Original Draft (XML Layout)

<div align="center" width="75%">

  <img width="40%" src="./images/old_design.gif" />

  <video controls width="75%" src="https://github.com/user-attachments/assets/6c1c0995-a737-40fc-be80-85c0458597e6">
    Your browser does not support the video tag.
  </video>

</div>

---

### 2. Modern Redesign (Jetpack Compose)

<div align="center" width="75%">

  <img width="40%" src="./images/modern_design.gif" />

  <video controls width="75%" src="https://github.com/user-attachments/assets/f82ed30c-8540-4f81-b455-fe9757d2ab3a">
    Your browser does not support the video tag.
  </video>

</div>

---

## 🛠️ Architecture & Technologies

- **Language:** [Kotlin](https://kotlinlang.org/)
- **UI (Redesign):** [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material 3)
- **UI (Original Version):** classic XML layouts with `ViewBinding`
- **Data Storage:** Jetpack `DataStore` (Preferences), entries serialized as JSON
- **Architecture:** `ViewModel` + `StateFlow` (`DiaryViewModel`, `LoginViewModel`), repository pattern (`DiaryRepository`)
- **Repository Link:** [https://github.com/Dima0687/secret-diary-kotlin-android](https://github.com/Dima0687/secret-diary-kotlin-android)

---

## 🚀 Installation & Usage with Android Studio

### 1. Clone the Repository
Open your terminal or Git Bash and clone the repository:
`git clone git@github.com:Dima0687/secret-diary-kotlin-android.git`

### 2. Open the Project in Android Studio
1. Launch **Android Studio**.
2. Select **Open** and navigate to the cloned project folder.
3. Wait for Gradle to load the project.

### 3. Run the App on an Emulator or a Physical Device

**Emulator:**
1. Create or start an Android Virtual Device (AVD) via the *Device Manager*.
2. Click the green **Run** button in Android Studio (or press `Shift + F10`).

**Physical Device via USB:**
1. Enable **Developer Options** on your phone (Settings → About Phone → tap the build number several times) and turn on **USB Debugging**.
2. Connect the device via USB cable and confirm the debugging prompt on your phone.
3. Select your device in Android Studio and click **Run**.

**Physical Device via Wi-Fi:**
1. In Developer Options, also enable **Wireless Debugging**.
2. Tap **Wireless debugging** — then pair the device via QR code from there.
3. In Android Studio: open the device selector → **Pair Devices Using Wi-Fi** → scan the QR code or enter the code manually.
4. Make sure your computer and phone are on the same Wi-Fi network. Afterwards, the device shows up in Android Studio like a normally connected device, and you can simply click **Run**.

### 4. Build an APK
1. Go to **Build** → **Generate App Bundles or APKs** → **Generate APKs**.
2. Once the build finishes, click **locate** in the bottom-right notification to open the folder containing `app-debug.apk`.
3. Transfer the APK to your phone and install it there.

</details>