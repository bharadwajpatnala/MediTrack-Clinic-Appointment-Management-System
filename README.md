# MediTrack – Clinic & Appointment Management System

Core Java console application demonstrating OOP, collections, generics, exceptions, CSV persistence, enums, cloning, immutability, Singleton, Factory-like bill creation, Observer-style console notifications, and Java Streams.

## Requirements
- JDK 8 or later (JDK 11+ recommended)
- No third-party dependencies

## Compile (Windows CMD, from project root)
```bat
mkdir out
dir /s /b src\main\java\*.java > sources.txt
javac -encoding UTF-8 -d out @sources.txt
```

## Run
```bat
java -cp out com.airtribe.meditrack.Main
```
Load saved CSV data:
```bat
java -cp out com.airtribe.meditrack.Main --loadData
```

Run manual tests:
```bat
java -cp out com.airtribe.meditrack.test.TestRunner
```

## Notes
The CSV implementation is intentionally simple and uses comma-separated fields. Values containing commas are normalized to spaces. This is suitable for the assignment's introductory CSV requirement, not a full RFC 4180 CSV parser.
