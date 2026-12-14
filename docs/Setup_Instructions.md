# Setup Instructions

1. Install a JDK (JDK 8 or later; JDK 11+ recommended).
2. Open Command Prompt and run `java -version` and `javac -version`.
3. Ensure the JDK `bin` directory is on PATH. Set `JAVA_HOME` to the JDK installation directory.
4. Open a terminal at the project root.
5. Compile:
   ```bat
   mkdir out
   dir /s /b src\main\java\*.java > sources.txt
   javac -encoding UTF-8 -d out @sources.txt
   ```
6. Run:
   ```bat
   java -cp out com.airtribe.meditrack.Main
   ```
7. Run manual tests:
   ```bat
   java -cp out com.airtribe.meditrack.test.TestRunner
   ```

Capture screenshots of the Java version commands and successful application/test execution before submission.
