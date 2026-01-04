package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class MinSessionDuration implements Function<List<SleepingSession>, SleepAnalysisResult> {
    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sleepingSessions) {
        Optional<SleepingSession> minSessionDuration = sleepingSessions.stream()
                .min(SleepingSession::compareTo);

        if (minSessionDuration.isPresent()) {
            int minutes = (int) minSessionDuration.get().getSessionDuration().toMinutes();
            return new SleepAnalysisResult("минимальная продолжительность сессии (в минутах)", minutes);
        }

        return new SleepAnalysisResult("минимальная продолжительность сессии (в минутах)", 0);
    }
}
