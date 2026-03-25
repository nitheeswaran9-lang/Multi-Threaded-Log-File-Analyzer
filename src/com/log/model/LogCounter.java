package com.log.model;

public class LogCounter {
    public int infoCount = 0;
    public int errorCount = 0;
    public int warningCount = 0;

    // Add counts from another object
    public synchronized void add(LogCounter other) {
        this.infoCount += other.infoCount;
        this.errorCount += other.errorCount;
        this.warningCount += other.warningCount;
    }
}