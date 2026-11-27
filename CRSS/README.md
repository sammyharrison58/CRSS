# SPAS Course Registration and Scheduling System (CRSS)

**CCS 3201 Software Engineering Principles**  
Version 0.2 – Lab 1 Requirements + Lab 2 Models

## Group Members
| Name | Registration |
|------|--------------|
| Sammy Harrison Libendi | CT204/124346/25 |
| Joseph Omondi Ougo | CT204/125695/25 |
| Jackson Gitahi | CT204/124271/25 |
| Derick Abade Okeyo | CT204/124348/25 |
| Linus Ayieko Omwoyo | CT204/124352/25 |

## Overview
A console-based Java implementation of the departmental Course Registration and Scheduling System described in the SRS.  
It covers the core use cases for **Student**, **Lecturer** and **Chairman of Department (CoD)**.

### Implemented Features
- Login with role-based access
- Student: view courses, register (with capacity / prerequisite / clash / credit-limit checks), view timetable, drop courses
- Lecturer: view assigned courses, view student lists, view teaching timetable, confirm assignments
- CoD: add/edit courses, assign lecturers, generate clash-free schedules, manage enrolments, set credit limits

### Domain Rules Enforced
- No student double-booking (DR-01)
- No lecturer double-booking (DR-02)
- Room capacity respected during generation
- Prerequisites must be satisfied (DR-04)
- Credit load within CoD-defined min/max (DR-05)

## Requirements
- **Java 17** or later
- Optional: Maven 3.6+ (for building the JAR)

## How to Run

### Option A – IntelliJ IDEA
1. File → Open → select the `CRSS` folder
2. Wait for Maven to import (or right-click `pom.xml` → Maven → Reload)
3. Open `src/main/java/com/spas/crss/Main.java`
4. Click the green Run button next to `main`

### Option B – VS Code
1. Open the `CRSS` folder in VS Code
2. Install the **Extension Pack for Java** (Microsoft) if not already installed
3. Open `Main.java` and press `F5` or use the Run button

### Option C – Command Line (Maven)
```bash
cd CRSS
mvn compile exec:java -Dexec.mainClass="com.spas.crss.Main"
```
Or build a runnable JAR:
```bash
mvn package
java -jar target/crss-1.0-SNAPSHOT.jar
```

### Option D – Plain javac (no Maven)
```bash
cd CRSS
mkdir -p out
javac -d out src/main/java/com/spas/crss/**/*.java src/main/java/com/spas/crss/*.java
java -cp out com.spas.crss.Main
```

## Demo Accounts
| Role | ID | Password |
|------|----|----------|
| Student | STU001 | stu123 |
| Student | STU002 | stu123 |
| Lecturer | LEC001 | lec123 |
| Lecturer | LEC002 | lec123 |
| CoD | COD001 | cod123 |

## Sample Workflow
1. Login as **COD001** → Assign remaining lecturers → Generate Schedule
2. Login as **STU001** → View courses → Register for several units → View timetable
3. Login as **LEC001** → View assigned courses and student lists

## Project Structure
```
CRSS/
├── pom.xml
├── README.md
└── src/main/java/com/spas/crss/
    ├── Main.java
    ├── model/
    │   ├── Student.java
    │   ├── Course.java
    │   ├── Lecturer.java
    │   ├── CoD.java
    │   ├── Registration.java
    │   └── Schedule.java
    ├── service/
    │   ├── DatabaseManager.java
    │   └── ScheduleGenerator.java
    └── ui/
        └── ConsoleUI.java
```

## Notes
- Data is held in memory (no external database). Restarting the application resets all data to the seeded sample.
- The schedule generator uses a simple greedy algorithm that respects room and lecturer availability.
- This is a teaching prototype that realises the class diagram, use cases and sequence diagrams from Lab 2.
