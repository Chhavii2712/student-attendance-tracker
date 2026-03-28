package com.attendance;

import java.util.Arrays;
import java.util.Map;

/**
 * Main entry point — demonstrates the Student Attendance Tracker.
 * Author : Chhavi Dubey | 24BAI10977
 * Date   : 29 March 2026
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║      Student Attendance Tracker — BYOP       ║");
        System.out.println("║   Chhavi Dubey  |  24BAI10977                ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");

        AttendanceService tracker = new AttendanceService();

        // ── Enrol Students ────────────────────────────────────────────────
        tracker.enrollStudent(new Student("24BAI001", "Chhavi Dubey",   "B.Tech AI", 2));
        tracker.enrollStudent(new Student("24BAI002", "Riya Sharma",    "B.Tech AI", 2));
        tracker.enrollStudent(new Student("24BAI003", "Ankit Verma",    "B.Tech AI", 2));
        tracker.enrollStudent(new Student("24BAI004", "Pooja Mishra",   "B.Tech AI", 2));
        tracker.enrollStudent(new Student("24BAI005", "Karan Tiwari",   "B.Tech AI", 2));

        // ── Mark Individual Attendance ────────────────────────────────────
        System.out.println("\n─── Marking Attendance: 2026-03-24 ───");
        tracker.markAttendance("24BAI001", "2026-03-24", "Java Programming", true);
        tracker.markAttendance("24BAI002", "2026-03-24", "Java Programming", true);
        tracker.markAttendance("24BAI003", "2026-03-24", "Java Programming", false);
        tracker.markAttendance("24BAI004", "2026-03-24", "Java Programming", true);
        tracker.markAttendance("24BAI005", "2026-03-24", "Java Programming", false);

        System.out.println("\n─── Marking Attendance: 2026-03-25 ───");
        tracker.markAttendance("24BAI001", "2026-03-25", "Java Programming", true);
        tracker.markAttendance("24BAI002", "2026-03-25", "Java Programming", false);
        tracker.markAttendance("24BAI003", "2026-03-25", "Java Programming", false);
        tracker.markAttendance("24BAI004", "2026-03-25", "Java Programming", true);
        tracker.markAttendance("24BAI005", "2026-03-25", "Java Programming", true);

        // ── Mark for Data Structures subject ─────────────────────────────
        System.out.println("\n─── Marking Attendance: 2026-03-24, Data Structures ───");
        tracker.markAttendance("24BAI001", "2026-03-24", "Data Structures", true);
        tracker.markAttendance("24BAI002", "2026-03-24", "Data Structures", false);
        tracker.markAttendance("24BAI003", "2026-03-24", "Data Structures", false);
        tracker.markAttendance("24BAI004", "2026-03-24", "Data Structures", false);
        tracker.markAttendance("24BAI005", "2026-03-24", "Data Structures", true);

        // ── Bulk Attendance ───────────────────────────────────────────────
        System.out.println("\n─── Bulk Mark: 2026-03-26, Data Structures (all present) ───");
        tracker.markBulkAttendance(
                Arrays.asList("24BAI001","24BAI002","24BAI003","24BAI004","24BAI005"),
                "2026-03-26", "Data Structures", true);

        // ── Print All Students with Overall % ─────────────────────────────
        tracker.printAllStudents();

        // ── Individual Report ─────────────────────────────────────────────
        tracker.printStudentReport("24BAI001");

        // ── Subject-wise Attendance ───────────────────────────────────────
        System.out.println("─── Subject-wise Attendance: 24BAI003 ───");
        System.out.printf("  Java Programming  : %.1f%%%n",
                tracker.getSubjectAttendance("24BAI003", "Java Programming"));
        System.out.printf("  Data Structures   : %.1f%%%n",
                tracker.getSubjectAttendance("24BAI003", "Data Structures"));

        // ── Daily Report ──────────────────────────────────────────────────
        System.out.println("\n─── Daily Report: 2026-03-24 | Java Programming ───");
        Map<String, Boolean> daily = tracker.getDailyReport("2026-03-24", "Java Programming");
        daily.forEach((roll, present) ->
                System.out.printf("  %-10s → %s%n", roll, present ? "PRESENT" : "ABSENT"));

        // ── Defaulters ────────────────────────────────────────────────────
        tracker.printDefaulters(75.0);

        // ── Exception Handling Demo ───────────────────────────────────────
        System.out.println("─── Exception Handling Demo ───");
        try {
            tracker.markAttendance("24BAI001", "2026-03-24", "Java Programming", true);
        } catch (IllegalStateException e) {
            System.out.println("  Caught: " + e.getMessage());
        }
        try {
            tracker.getAttendancePercentage("INVALID99");
        } catch (Exception e) {
            System.out.println("  Caught: " + e.getMessage());
        }

        System.out.printf("%n═══ Total Students Enrolled: %d ═══%n",
                tracker.getTotalStudents());
    }
}
