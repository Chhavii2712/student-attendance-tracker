package com.attendance;

/**
 * Represents a single attendance record for a student on a given date.
 */
public class AttendanceRecord {
    private String date;       // format: YYYY-MM-DD
    private String subject;
    private boolean present;

    public AttendanceRecord(String date, String subject, boolean present) {
        this.date    = date;
        this.subject = subject;
        this.present = present;
    }

    public String  getDate()    { return date; }
    public String  getSubject() { return subject; }
    public boolean isPresent()  { return present; }

    @Override
    public String toString() {
        return String.format("%s | %-20s | %s",
                date, subject, present ? "PRESENT" : "ABSENT");
    }
}
