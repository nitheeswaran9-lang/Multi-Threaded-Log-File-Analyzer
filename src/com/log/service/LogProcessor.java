package com.log.service;

import java.util.List;
import com.log.model.LogCounter;

public class LogProcessor extends Thread {

    private List<String> logs;
    private LogCounter counter;

    public LogProcessor(List<String> logs, LogCounter counter) {
        this.logs = logs;
        this.counter = counter;
    }

    @Override
    public void run() {
        for (String line : logs) {
            if (line.contains("INFO")) {
                counter.infoCount++;
            } else if (line.contains("ERROR")) {
                counter.errorCount++;
            } else if (line.contains("WARNING")) {
                counter.warningCount++;
            }
        }
    }
}