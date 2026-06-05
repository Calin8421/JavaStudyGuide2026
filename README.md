# Java Study Guide Project

This folder contains a runnable Java study-guide project that demonstrates the topics from the exam checklist.

## Run With Command Line JDK

From this folder:

```powershell
$sources = Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName }
javac -d out $sources
java -cp out studyguide.Main
```

The main project is Java 8 compatible.

If `javac` is not on PATH, install a JDK and either set `JAVA_HOME` or add the JDK `bin` folder to PATH.
The helper scripts look for Java in this order:

1. `JAVA_HOME`
2. `javac` / `java` on PATH
3. This computer's IntelliJ bundled JDK fallback

```powershell
.\compile-run.ps1
```

For the GUI:

```powershell
.\launch-gui.ps1
```

## GUI Launcher

To open the Swing launcher:

```powershell
.\launch-gui.ps1
```

The GUI has:

- `Run all demos in CMD`: opens a new Command Prompt and runs `compile-run.bat`.
- `Run demo`: opens a new Command Prompt and runs only that selected demo.
- `Open demo code`: opens the selected study-guide class.
- `Open object code`: opens the object/domain class connected to that demo.

You can also run one demo directly:

```powershell
.\run-demo.ps1 object-methods
```

Useful screenshot-specific demo IDs:

```powershell
.\run-demo.ps1 exam-rental
.\run-demo.ps1 exam-apartment
.\run-demo.ps1 exam-external-libs
```

After generating the external-library templates, compile them with:

```powershell
.\compile-templates.ps1
```

## Optional JDK 9 Module Example

JDK 9 introduced modules. Compile the optional module example with JDK 9+:

```powershell
javac -d mods\studyguide.module jdk9-module\module-info.java jdk9-module\studyguide\moduleexample\ModuleDemo.java
java --module-path mods -m studyguide.module/studyguide.moduleexample.ModuleDemo
```

## What To Look At

- `src/studyguide/Main.java`: small runner that calls each demo class.
- `src/studyguide/objects/`: object/domain classes such as `Person`, `Address`, `Vehicle`, `Invoice`, and `ImmutableMoney`.
- `src/studyguide/guide/`: study-guide demo classes such as `ObjectMethodsDemo`, `IoSerializationDemo`, `NetworkDemo`, and `ConcurrencyDemo`.
- `src/studyguide/objects/rental/` and `src/studyguide/guide/ExamRentalSubjectDemo.java`: exam-style car-rental subject from the screenshots.
- `src/studyguide/objects/apartment/` and `src/studyguide/guide/ExamApartmentSubjectDemo.java`: exam-style apartment-sales subject from the screenshots.
- `src/studyguide/guide/ExamExternalLibrariesDemo.java`: SQLite, MongoDB, and JavaFX templates for topics that need external libraries.
- `jdk9-module/`: JDK 9 module syntax and Java reactive streams example.
- `lib-build-notes.txt`: quick notes for JAR/build tools and IDE use.
