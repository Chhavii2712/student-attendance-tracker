# 📋 Student Attendance Tracker

**BYOP (Bring Your Own Project) — Java Course Capstone**
**Author:** Chhavi Dubey | **Reg. No.:** 24BAI10977
**Date:** 29 March 2026

---

## 📌 What is this project?

A console-based **Student Attendance Tracker** built in Java that allows faculty to enrol students, mark daily subject-wise attendance, generate individual and daily reports, calculate attendance percentages, and automatically flag defaulters — all in memory using core Java data structures.

This project applies core Java concepts covered in the course:

| Concept | Where Used |
|---|---|
| OOP (Classes, Encapsulation) | `Student`, `AttendanceRecord`, `AttendanceService` |
| Collections & Generics | `HashMap`, `List<AttendanceRecord>`, `Map<String, Boolean>` |
| Exception Handling | Duplicate entry, unknown student, `try-catch` |
| Java Streams & Lambdas | Filtering, counting, sorting, percentage calculation |
| Bulk Operations | `markBulkAttendance()` with `List<String>` |
| Unit Testing (JUnit 5) | `AttendanceServiceTest.java` — 8 tests |
| Maven Build System | `pom.xml` with Java 17 + JUnit 5 |

---

## 📁 Project Structure

```
student-attendance-tracker/
├── pom.xml
└── src/
    ├── main/java/com/attendance/
    │   ├── Student.java              # Student entity
    │   ├── AttendanceRecord.java     # Single attendance record
    │   ├── AttendanceService.java    # Core business logic
    │   └── Main.java                 # Entry point / demo
    └── test/java/com/attendance/
        └── AttendanceServiceTest.java  # JUnit 5 tests (8 cases)
```

---

## ⚙️ Prerequisites

- **Java 17+** — [Download](https://adoptium.net/)
- **Maven 3.8+** — [Download](https://maven.apache.org/download.cgi)

Verify:
```bash
java -version
mvn -version
```

---

## 🚀 How to Run

### 1. Clone the Repository
```bash
git clone https://github.com/Chhavii2712/student-attendance-tracker
cd student-attendance-tracker
```

### 2. Build
```bash
mvn clean package
```

### 3. Run
```bash
java -jar target/student-attendance-tracker-1.0.0.jar
```

---

## 🧪 Running Tests

```bash
mvn test
```

Expected: **8 tests passed, 0 failed.**

---

## ✨ Features

- 🎓 **Enrol / Remove Students** with roll number, name, branch, semester
- ✅ **Mark Attendance** per student, per subject, per date (with duplicate prevention)
- 📦 **Bulk Attendance** — mark all students present/absent in one call
- 📊 **Overall & Subject-wise Attendance %** using Java Streams
- 📅 **Daily Report** — who was present/absent on a given date for a subject
- ⚠️ **Defaulters List** — automatically flag students below a threshold (e.g. 75%)
- 🔒 **Exception Handling** — duplicate entries, unknown roll numbers

---

## 💡 Sample Output

```
╔══════════════════════════════════════════════╗
║      Student Attendance Tracker — BYOP       ║
║   Chhavi Dubey  |  24BAI10977                ║
╚══════════════════════════════════════════════╝

✔ Enrolled: Chhavi Dubey (24BAI001)
✔ Marked PRESENT for Chhavi Dubey on 2026-03-24 (Java Programming)
...

═══════════════ ENROLLED STUDENTS ════════════════
  [24BAI001] Chhavi Dubey | B.Tech AI | Sem 2  | Overall: 100.0%
  [24BAI003] Ankit Verma  | B.Tech AI | Sem 2  | Overall:  33.3%
...

─── Defaulters (below 75%) ─────────────────────
  [24BAI003] Ankit Verma  → 33.3%
  [24BAI005] Karan Tiwari → 50.0%
```

---

## 📄 License

Submitted as an academic capstone (BYOP) for the Java Programming course at VIT.
