# Java Study Guide Project

This is a runnable Java study guide with console demos, a Swing GUI launcher, and exam-style mini-project examples.

## Requirements

Install a **JDK**, not only a JRE. The project is Java 8 compatible.

The helper scripts look for Java in this order:

1. `JAVA_HOME`
2. `javac` / `java` on PATH
3. This computer's IntelliJ bundled JDK fallback

## Recommended: Run The GUI

From this folder, open PowerShell and run:

```powershell
.\launch-gui.ps1
```

The GUI lets you:

- run all demos
- run one selected demo
- open the demo source code
- open the related object/model source code

## Command-Line Usage

Run all demos without the GUI:

```powershell
.\compile-run.ps1
```

Run one specific demo:

```powershell
.\run-demo.ps1 object-methods
```

Useful demo IDs:

```text
object-methods
basics
oop
interfaces
io
reflection
collections
concurrency
network
patterns
data-formats
exam-rental
exam-apartment
exam-external-libs
swing-mvc
```

Examples:

```powershell
.\run-demo.ps1 oop
.\run-demo.ps1 interfaces
.\run-demo.ps1 exam-rental
.\run-demo.ps1 exam-apartment
.\run-demo.ps1 swing-mvc
```

After running `exam-external-libs`, compile the generated templates with:

```powershell
.\compile-templates.ps1
```

## Manual Compile Command

If you do not want to use the scripts:

```powershell
$sources = Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName }
javac -d out $sources
java -cp out studyguide.Main
```

To run the GUI manually after compiling:

```powershell
java -cp out studyguide.StudyGuideGui
```

## Separate TCP / UDP Server And Client Classes

The main `network` demo runs automatically, but the project also includes the classic exam structure with separate classes and no internal thread:

```text
src/studyguide/network/UDPServer.java
src/studyguide/network/UDPClient.java
src/studyguide/network/UDPObjectServer.java
src/studyguide/network/UDPObjectClient.java
src/studyguide/network/TCPServer.java
src/studyguide/network/TCPClient.java
```

Compile first:

```powershell
.\compile-run.ps1
```

Then run UDP in two terminals:

```powershell
java -cp out studyguide.network.UDPServer
java -cp out studyguide.network.UDPClient
```

Run TCP in two terminals:

```powershell
java -cp out studyguide.network.TCPServer
java -cp out studyguide.network.TCPClient
```

Run serialized object over UDP in two terminals:

```powershell
java -cp out studyguide.network.UDPObjectServer
java -cp out studyguide.network.UDPObjectClient
```

## Project Structure

- `src/studyguide/StudyGuideGui.java`: Swing launcher GUI.
- `src/studyguide/Main.java`: runs all console demos.
- `src/studyguide/DemoRunner.java`: runs one selected demo by ID.
- `src/studyguide/guide/`: study-guide demo classes.
- `src/studyguide/objects/`: object/domain classes used by the demos.
- `src/studyguide/objects/rental/`: car-rental exam-style model.
- `src/studyguide/objects/apartment/`: apartment-sales exam-style model.
- `jdk9-module/`: optional JDK 9 module/reactive-stream example.
- `lib-build-notes.txt`: notes for JAR, Maven, Gradle, Ant, profiling, and tests.
