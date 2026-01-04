package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.util.List;
import java.util.function.Function;
import java.util.stream.IntStream;

public class NumberOfSleeplessNights implements Function<List<SleepingSession>, SleepAnalysisResult> {
    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sleepingSessions) {
        if (sleepingSessions.isEmpty()) {
            return new SleepAnalysisResult("количество бессонных ночей", 0);
        }

        LocalDate startSession = sleepingSessions.getFirst().getFallingAsleep().toLocalDate();
        LocalDate finishSession = sleepingSessions.getLast().getWakingUp().toLocalDate();

        int totalNights = Period.between(startSession, finishSession).getDays();

        int startNightIndex = 0;
        LocalTime firstSleepTime = sleepingSessions.getFirst().getFallingAsleep().toLocalTime();

        if (firstSleepTime.isAfter(LocalTime.NOON)) {
            startNightIndex = 1;
        }

        int countSleeplessNights = (int) IntStream.rangeClosed(startNightIndex, totalNights)
                .mapToObj(startSession::plusDays)
                .filter(date -> !isSleepNight(sleepingSessions, date))
                .count();

        return new SleepAnalysisResult("количество бессонных ночей", countSleeplessNights);
    }

    private boolean isSleepNight(List<SleepingSession> sleepingSessions, LocalDate date) {
        LocalDateTime startNight = date.atStartOfDay();
        LocalDateTime finishNight = startNight.plusHours(6);

        return sleepingSessions.stream()
                .anyMatch(sleepingSession ->
                        sleepingSession.getFallingAsleep().isBefore(finishNight) &&
                                sleepingSession.getWakingUp().isAfter(startNight));
    }
}
