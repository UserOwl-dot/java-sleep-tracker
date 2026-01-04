package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepStatus;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;
import java.util.function.Function;

public class NumberOfSessionsWithBadQuality implements Function<List<SleepingSession>, SleepAnalysisResult> {
    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sleepingSessions) {
        int countBadSessions = (int) sleepingSessions.stream()
                .filter(sleepingSession -> sleepingSession.getStatus().equals(SleepStatus.BAD))
                .count();

        return new SleepAnalysisResult("количество сессий с плохим качество сна", countBadSessions);
    }
}
