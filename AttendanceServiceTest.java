package com.attendance;

import org.junit.jupiter.api.*;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for AttendanceService.
 */
class AttendanceServiceTest {

    private AttendanceService tracker;

    @BeforeEach
    void setUp() {
        tracker = new AttendanceService();
        tracker.enrollStudent(new Student("S001", "Chhavi Dubey", "B.Tech AI", 2));
        tracker.enrollStudent(new Student("S002", "Riya Sharma",  "B.Tech AI", 2));
        tracker.enrollStudent(new Student("S003", "Ankit Verma",  "B.Tech AI", 2));
    }

    @Test
    @DisplayName("Attendance percentage calculated correctly")
    void testAttendancePercentage() {
        tracker.markAttendance("S001", "2026-03-01", "Java", true);
        tracker.markAttendance("S001", "2026-03-02", "Java", true);
        tracker.markAttendance("S001", "2026-03-03", "Java", false);
        tracker.markAttendance("S001", "2026-03-04", "Java", true);
        // 3 present out of 4 = 75%
        assertEquals(75.0, tracker.getAttendancePercentage("S001"), 0.01);
    }

    @Test
    @DisplayName("Zero attendance for student with no records")
    void testZeroPercentageNoRecords() {
        assertEquals(0.0, tracker.getAttendancePercentage("S001"), 0.01);
    }

    @Test
    @DisplayName("Subject-wise attendance is accurate")
    void testSubjectAttendance() {
        tracker.markAttendance("S001", "2026-03-01", "Java", true);
        tracker.markAttendance("S001", "2026-03-01", "Maths", false);
        tracker.markAttendance("S001", "2026-03-02", "Java", false);
        assertEquals(50.0, tracker.getSubjectAttendance("S001", "Java"), 0.01);
        assertEquals(0.0,  tracker.getSubjectAttendance("S001", "Maths"), 0.01);
    }

    @Test
    @DisplayName("Duplicate attendance entry throws IllegalStateException")
    void testDuplicateAttendance() {
        tracker.markAttendance("S001", "2026-03-01", "Java", true);
        assertThrows(IllegalStateException.class, () ->
                tracker.markAttendance("S001", "2026-03-01", "Java", false));
    }

    @Test
    @DisplayName("Defaulters list correctly identifies students below threshold")
    void testDefaulters() {
        // S001: 1/2 = 50%
        tracker.markAttendance("S001", "2026-03-01", "Java", true);
        tracker.markAttendance("S001", "2026-03-02", "Java", false);
        // S002: 2/2 = 100%
        tracker.markAttendance("S002", "2026-03-01", "Java", true);
        tracker.markAttendance("S002", "2026-03-02", "Java", true);

        List<Student> defaulters = tracker.getDefaulters(75.0);
        assertEquals(1, defaulters.size());
        assertEquals("S001", defaulters.get(0).getRollNumber());
    }

    @Test
    @DisplayName("Daily report returns correct present/absent map")
    void testDailyReport() {
        tracker.markAttendance("S001", "2026-03-01", "Java", true);
        tracker.markAttendance("S002", "2026-03-01", "Java", false);
        Map<String, Boolean> report = tracker.getDailyReport("2026-03-01", "Java");
        assertTrue(report.get("S001"));
        assertFalse(report.get("S002"));
    }

    @Test
    @DisplayName("Enrolling duplicate roll number throws IllegalArgumentException")
    void testDuplicateEnrollment() {
        assertThrows(IllegalArgumentException.class, () ->
                tracker.enrollStudent(new Student("S001", "Duplicate", "CSE", 1)));
    }

    @Test
    @DisplayName("Getting report for unknown student throws NoSuchElementException")
    void testUnknownStudent() {
        assertThrows(java.util.NoSuchElementException.class, () ->
                tracker.getAttendancePercentage("UNKNOWN"));
    }

    @Test
    @DisplayName("Total student count is correct")
    void testTotalStudents() {
        assertEquals(3, tracker.getTotalStudents());
    }
}
