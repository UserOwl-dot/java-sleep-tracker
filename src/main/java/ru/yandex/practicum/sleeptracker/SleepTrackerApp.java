package ru.yandex.practicum.sleeptracker;

import ru.yandex.practicum.sleeptracker.functions.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SleepTrackerApp {
    private static List<Function<List<SleepingSession>, SleepAnalysisResult>> functions;

    static {
        functions = new ArrayList<>();
        functions.add(new NumberOfSleepSessions());
        functions.add(new MinSessionDuration());
        functions.add(new MaxSessionDuration());
        functions.add(new AvgSessionDuration());
        functions.add(new NumberOfSessionsWithBadQuality());
        functions.add(new NumberOfSleeplessNights());
        functions.add(new ClassifyingUser());
    }

    private static Scanner scanner = new Scanner(System.in);
    private static List<SleepingSession> sleepSessions;

    public static void main(String[] args) throws FileNotFoundException {
        System.out.println("Напишите путь к файлу с логом сна");
        String filePath = scanner.nextLine();
        try (BufferedReader sleepLog = new BufferedReader(new FileReader(filePath))) {
            sleepSessions = sleepLog.lines()
                    .map(SleepingSession::new)
                    .collect(Collectors.toList());
            functions.stream()
                    .forEach(function -> {
                        SleepAnalysisResult result = function.apply(sleepSessions);
                        System.out.println(result.getDescription() + ": " + result.getResult());
                    });
        } catch (FileNotFoundException ex) {
            System.out.println("Ошибка, файл не найден " + ex.getMessage());
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}