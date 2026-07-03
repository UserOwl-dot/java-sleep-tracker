package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.Chronotype;
import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ClassifyingUser implements Function<List<SleepingSession>, SleepAnalysisResult> {
    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sleepingSessions) {
        if (sleepingSessions.isEmpty()) {
            return new SleepAnalysisResult("Ваш хронотип", "Голубь");
        }

        LocalDate startSession = sleepingSessions.getFirst().getFallingAsleep().toLocalDate();
        LocalDate finishSession = sleepingSessions.getLast().getWakingUp().toLocalDate();

        int totalNights = Period.between(startSession, finishSession).getDays();

        int startNightIndex = 0;
        LocalTime firstSleepTime = sleepingSessions.getFirst().getFallingAsleep().toLocalTime();

        if (firstSleepTime.isAfter(LocalTime.NOON)) {
            startNightIndex = 1;
        }

        Map<Chronotype, Long> counts = IntStream.rangeClosed(startNightIndex, totalNights)
                .mapToObj(startSession::plusDays)
                .map(localDate -> findNightSession(sleepingSessions, localDate))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .map(this::typeOfSession)
                .collect(Collectors.groupingBy(
                        type -> type,
                        Collectors.counting()
                ));

        int countOwl = counts.getOrDefault(Chronotype.OWL, 0L).intValue();
        int countLark = counts.getOrDefault(Chronotype.LARK, 0L).intValue();
        int countDove = counts.getOrDefault(Chronotype.DOVE, 0L).intValue();

        if (countOwl > countLark) {
            if (countOwl > countDove) {
                return new SleepAnalysisResult("Ваш хронотип", "Сова");
            } else {
                return new SleepAnalysisResult("Ваш хронотип", "Голубь");
            }
        } else if (countOwl == countLark) {
            return new SleepAnalysisResult("Ваш хронотип", "Голубь");
        }
        return new SleepAnalysisResult("Ваш хронотип", "Жаворонок");
    }


    /*Проверка на ночную сессию*/
    private Optional<SleepingSession> findNightSession(List<SleepingSession> sleepingSessions, LocalDate date) {
        LocalDateTime startNight = date.atStartOfDay();
        LocalDateTime finishNight = startNight.plusHours(6);

        return sleepingSessions.stream()
                .filter(sleepingSession ->
                        sleepingSession.getFallingAsleep().isBefore(finishNight) &&
                                sleepingSession.getWakingUp().isAfter(startNight))
                .findFirst();
    }

    /*Определение типа сессии*/
    private Chronotype typeOfSession(SleepingSession sleepingSession) {
        LocalTime fallTime = sleepingSession.getFallingAsleep().toLocalTime();
        LocalTime wakeTime = sleepingSession.getWakingUp().toLocalTime();

        if (fallTime.isAfter(LocalTime.of(23, 0)) &&
                wakeTime.isAfter(LocalTime.of(9, 0))) {
            return Chronotype.OWL;
        }

        if (fallTime.isBefore(LocalTime.of(22, 0)) &&
                wakeTime.isBefore(LocalTime.of(7, 0))) {
            return Chronotype.LARK;
        }

        return Chronotype.DOVE;
    }
}
