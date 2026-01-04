package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;
import java.util.function.Function;

public class AvgSessionDuration implements Function<List<SleepingSession>, SleepAnalysisResult> {
    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sleepingSessions) {
        if (sleepingSessions.isEmpty()) {
            return new SleepAnalysisResult("средняя продолжительность сессии (в минутах)", 0);
        }
        int sumSessionDuration = sleepingSessions.stream()
                .mapToInt(sleepingSession -> (int) sleepingSession.getSessionDuration().toMinutes())
                .sum();
        int avgDuration = sumSessionDuration / sleepingSessions.size();

        return new SleepAnalysisResult("средняя продолжительность сессии (в минутах)", avgDuration);
    }
}
