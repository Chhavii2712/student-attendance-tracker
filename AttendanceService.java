package com.attendance;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Core service for the Student Attendance Tracker.
 * Demonstrates: Collections, Generics, Streams, Exception Handling, OOP.
 */
public class AttendanceService {

    // roll number → Student
    private final Map<String, Student> students = new HashMap<>();

    // roll number → list of attendance records
    private final Map<String, List<AttendanceRecord>> attendanceLog = new HashMap<>();

    // ─────────────────────────────────────────────
    //  Student Management
    // ─────────────────────────────────────────────

    public void enrollStudent(Student student) {
        if (students.containsKey(student.getRollNumber())) {
            throw new IllegalArgumentException(
                    "Student with roll number " + student.getRollNumber() + " is already enrolled.");
        }
        students.put(student.getRollNumber(), student);
        attendanceLog.put(student.getRollNumber(), new ArrayList<>());
        System.out.println("✔ Enrolled: " + student.getName() + " (" + student.getRollNumber() + ")");
    }

    public void removeStudent(String rollNumber) {
        getStudentOrThrow(rollNumber);
        students.remove(rollNumber);
        attendanceLog.remove(rollNumber);
        System.out.println("✔ Removed student: " + rollNumber);
    }

    // ─────────────────────────────────────────────
    //  Mark Attendance
    // ─────────────────────────────────────────────

    public void markAttendance(String rollNumber, String date, String subject, boolean present) {
        getStudentOrThrow(rollNumber);
        List<AttendanceRecord> records = attendanceLog.get(rollNumber);

        // Prevent duplicate entry for same date + subject
        boolean duplicate = records.stream()
                .anyMatch(r -> r.getDate().equals(date) && r.getSubject().equals(subject));
        if (duplicate) {
            throw new IllegalStateException(
                    "Attendance for " + rollNumber + " on " + date + " for " + subject + " already marked.");
        }

        records.add(new AttendanceRecord(date, subject, present));
        System.out.printf("✔ Marked %s for %s on %s (%s)%n",
                present ? "PRESENT" : "ABSENT",
                students.get(rollNumber).getName(), date, subject);
    }

    /**
     * Mark attendance for an entire list of students for a given date and subject.
     */
    public void markBulkAttendance(List<String> rollNumbers, String date,
                                   String subject, boolean present) {
        for (String roll : rollNumbers) {
            markAttendance(roll, date, subject, present);
        }
    }

    // ─────────────────────────────────────────────
    //  Reports & Statistics
    // ─────────────────────────────────────────────

    /**
     * Returns attendance percentage for a student across all subjects.
     */
    public double getAttendancePercentage(String rollNumber) {
        getStudentOrThrow(rollNumber);
        List<AttendanceRecord> records = attendanceLog.get(rollNumber);
        if (records.isEmpty()) return 0.0;

        long present = records.stream().filter(AttendanceRecord::isPresent).count();
        return (present * 100.0) / records.size();
    }

    /**
     * Returns attendance percentage for a student in a specific subject.
     */
    public double getSubjectAttendance(String rollNumber, String subject) {
        getStudentOrThrow(rollNumber);
        List<AttendanceRecord> subjectRecords = attendanceLog.get(rollNumber).stream()
                .filter(r -> r.getSubject().equalsIgnoreCase(subject))
                .collect(Collectors.toList());

        if (subjectRecords.isEmpty()) return 0.0;
        long present = subjectRecords.stream().filter(AttendanceRecord::isPresent).count();
        return (present * 100.0) / subjectRecords.size();
    }

    /**
     * Returns list of students with attendance below the given threshold (%).
     */
    public List<Student> getDefaulters(double threshold) {
        return students.values().stream()
                .filter(s -> getAttendancePercentage(s.getRollNumber()) < threshold)
                .sorted(Comparator.comparing(Student::getRollNumber))
                .collect(Collectors.toList());
    }

    /**
     * Returns all attendance records for a student.
     */
    public List<AttendanceRecord> getStudentReport(String rollNumber) {
        getStudentOrThrow(rollNumber);
        return Collections.unmodifiableList(attendanceLog.get(rollNumber));
    }

    /**
     * Returns attendance records for a specific date across all students.
     */
    public Map<String, Boolean> getDailyReport(String date, String subject) {
        Map<String, Boolean> report = new LinkedHashMap<>();
        for (Map.Entry<String, List<AttendanceRecord>> entry : attendanceLog.entrySet()) {
            String roll = entry.getKey();
            entry.getValue().stream()
                    .filter(r -> r.getDate().equals(date) && r.getSubject().equalsIgnoreCase(subject))
                    .findFirst()
                    .ifPresent(r -> report.put(roll, r.isPresent()));
        }
        return report;
    }

    // ─────────────────────────────────────────────
    //  Print Helpers
    // ─────────────────────────────────────────────

    public void printAllStudents() {
        System.out.println("\n═══════════════ ENROLLED STUDENTS ════════════════");
        if (students.isEmpty()) { System.out.println("  (none)"); return; }
        students.values().stream()
                .sorted(Comparator.comparing(Student::getRollNumber))
                .forEach(s -> System.out.printf("  %-30s | Overall: %.1f%%%n",
                        s, getAttendancePercentage(s.getRollNumber())));
        System.out.println("═══════════════════════════════════════════════════\n");
    }

    public void printStudentReport(String rollNumber) {
        Student s = getStudentOrThrow(rollNumber);
        System.out.println("\n─── Attendance Report: " + s.getName() + " ───");
        List<AttendanceRecord> records = attendanceLog.get(rollNumber);
        if (records.isEmpty()) { System.out.println("  No records found."); return; }
        records.forEach(r -> System.out.println("  " + r));
        System.out.printf("  Overall Attendance: %.1f%%%n",
                getAttendancePercentage(rollNumber));
        System.out.println();
    }

    public void printDefaulters(double threshold) {
        System.out.printf("%n─── Defaulters (below %.0f%%) ──────────────────────%n", threshold);
        List<Student> defaulters = getDefaulters(threshold);
        if (defaulters.isEmpty()) {
            System.out.println("  No defaulters. All students meet the requirement.");
        } else {
            defaulters.forEach(s -> System.out.printf("  %-30s → %.1f%%%n",
                    s, getAttendancePercentage(s.getRollNumber())));
        }
        System.out.println();
    }

    // ─────────────────────────────────────────────
    //  Helper
    // ─────────────────────────────────────────────

    private Student getStudentOrThrow(String rollNumber) {
        Student s = students.get(rollNumber);
        if (s == null) throw new NoSuchElementException(
                "No student found with roll number: " + rollNumber);
        return s;
    }

    public int getTotalStudents() { return students.size(); }
}
