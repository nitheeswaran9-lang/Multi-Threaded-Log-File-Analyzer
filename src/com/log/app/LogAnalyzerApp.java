package com.log.app;

import java.io.*;
import java.util.*;

import com.log.model.LogCounter;
import com.log.service.LogProcessor;

public class LogAnalyzerApp {

    public static void main(String[] args) {

        List<String> allLogs = new ArrayList<>();

        // Step 1: Read file
        try (BufferedReader br = new BufferedReader(new FileReader("log.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                allLogs.add(line);
            }
        } catch (Exception e) {
            System.out.println("Error reading file!");
            return;
        }

        // Step 2: Split logs into parts (for threads)
        int mid = allLogs.size() / 2;

        List<String> part1 = allLogs.subList(0, mid);
        List<String> part2 = allLogs.subList(mid, allLogs.size());

        // Step 3: Create counters
        LogCounter counter1 = new LogCounter();
        LogCounter counter2 = new LogCounter();

        // Step 4: Create threads
        LogProcessor t1 = new LogProcessor(part1, counter1);
        LogProcessor t2 = new LogProcessor(part2, counter2);

        // Step 5: Start threads
        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Step 6: Combine results
        LogCounter finalCounter = new LogCounter();
        finalCounter.add(counter1);
        finalCounter.add(counter2);

        // Step 7: Print output
        System.out.println("INFO Count: " + finalCounter.infoCount);
        System.out.println("ERROR Count: " + finalCounter.errorCount);
        System.out.println("WARNING Count: " + finalCounter.warningCount);
    }
}