package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ru.yandex.practicum.sleeptracker.functions.*;

import java.util.ArrayList;
import java.util.List;

public class SleepTrackerAppTest {

    /*Сессии сна*/
    private static SleepingSession sleepingSession1;
    private static SleepingSession sleepingSession2;
    private static SleepingSession sleepingSession3;
    private static SleepingSession sleepingSession4;

    /*Функции*/
    private static NumberOfSleepSessions numberOfSleepSessions;
    private static MinSessionDuration minSessionDuration;
    private static MaxSessionDuration maxSessionDuration;
    private static AvgSessionDuration avgSessionDuration;
    private static NumberOfSessionsWithBadQuality numberOfSessionsWithBadQuality;
    private static NumberOfSleeplessNights numberOfSleeplessNights;
    private static ClassifyingUser classifyingUser;

    @BeforeAll
    public static void beforeAll() {
        numberOfSleepSessions = new NumberOfSleepSessions();
        minSessionDuration = new MinSessionDuration();
        maxSessionDuration = new MaxSessionDuration();
        avgSessionDuration = new AvgSessionDuration();
        numberOfSessionsWithBadQuality = new NumberOfSessionsWithBadQuality();
        numberOfSleeplessNights = new NumberOfSleeplessNights();
        classifyingUser = new ClassifyingUser();
        sleepingSession1 = new SleepingSession("01.10.25 23:15;02.10.25 07:30;GOOD"); // 495 минут
        sleepingSession2 = new SleepingSession("02.10.25 23:50;03.10.25 06:40;NORMAL"); // 410 минут
        sleepingSession3 = new SleepingSession("03.10.25 14:10;03.10.25 15:00;NORMAL"); // 50 минут
        sleepingSession4 = new SleepingSession("03.10.25 23:40;04.10.25 08:00;BAD"); // 500
    }

    /*Два теста для подсчёта общего кол-ва сессий за предоставленный период*/
    @Test
    public void testShouldBeReturn4() {
        List<SleepingSession> sleepingSessions = List.of(
                sleepingSession1,
                sleepingSession2,
                sleepingSession3,
                sleepingSession4
        );
        SleepAnalysisResult sleepAnalysisResult = numberOfSleepSessions.apply(sleepingSessions);

        int expected = 4;
        int result = (int) sleepAnalysisResult.getResult();

        assertEquals(expected, result);
    }

    @Test
    public void testShouldBeReturn0() {
        List<SleepingSession> sleepingSessions = new ArrayList<>();
        SleepAnalysisResult sleepAnalysisResult = numberOfSleepSessions.apply(sleepingSessions);

        int expected = 0;
        int result = (int) sleepAnalysisResult.getResult();

        assertEquals(expected, result);
    }


    /*Тесты для проверки нахождения минимальной сессии сна за предоставленный период*/
    @Test
    public void testShouldBeReturn50() {
        List<SleepingSession> sleepingSessions = List.of(
                sleepingSession1,
                sleepingSession2,
                sleepingSession3,
                sleepingSession4
        );
        SleepAnalysisResult sleepAnalysisResult = minSessionDuration.apply(sleepingSessions);

        int expected = 50;
        int result = (int) sleepAnalysisResult.getResult();

        assertEquals(expected, result);
    }

    @Test
    public void testShouldBeReturn0IfListIsEmptyForMinSessionDuration() {
        List<SleepingSession> sleepingSessions = new ArrayList<>();
        SleepAnalysisResult sleepAnalysisResult = minSessionDuration.apply(sleepingSessions);

        int expected = 0;
        int result = (int) sleepAnalysisResult.getResult();

        assertEquals(expected, result);
    }

    /*Тесты для проверки нахождения максимальной сессии сна за предоставленный период*/
    @Test
    public void testShouldBeReturn440() {
        List<SleepingSession> sleepingSessions = List.of(
                sleepingSession1,
                sleepingSession2,
                sleepingSession3,
                sleepingSession4
        );
        SleepAnalysisResult sleepAnalysisResult = maxSessionDuration.apply(sleepingSessions);

        int expected = 500;
        int result = (int) sleepAnalysisResult.getResult();

        assertEquals(expected, result);
    }

    @Test
    public void testShouldBeReturn0IfListIsEmptyForMaxSessionDuration() {
        List<SleepingSession> sleepingSessions = new ArrayList<>();
        SleepAnalysisResult sleepAnalysisResult = maxSessionDuration.apply(sleepingSessions);

        int expected = 0;
        int result = (int) sleepAnalysisResult.getResult();

        assertEquals(expected, result);
    }

    /*Тесты для проверки нахождения средней продолжительности сессии*/
    @Test
    public void testShouldBeReturn363() {
        List<SleepingSession> sleepingSessions = List.of(
                sleepingSession1,
                sleepingSession2,
                sleepingSession3,
                sleepingSession4
        );
        SleepAnalysisResult sleepAnalysisResult = avgSessionDuration.apply(sleepingSessions);
        int expected = 363;
        int result = (int) sleepAnalysisResult.getResult();

        assertEquals(expected, result);
    }

    @Test
    public void testShouldBeReturn0IfListIsEmptyForAvgSessionDuration() {
        List<SleepingSession> sleepingSessions = new ArrayList<>();
        SleepAnalysisResult sleepAnalysisResult = avgSessionDuration.apply(sleepingSessions);

        int expected = 0;
        int result = (int) sleepAnalysisResult.getResult();

        assertEquals(expected, result);
    }

    /*Тест для проверки кол-ва сессий с плохим качеством сна*/
    @Test
    public void testShouldBeReturn1() {
        List<SleepingSession> sleepingSessions = List.of(
                sleepingSession1,
                sleepingSession2,
                sleepingSession3,
                sleepingSession4
        );
        SleepAnalysisResult sleepAnalysisResult = numberOfSessionsWithBadQuality.apply(sleepingSessions);

        int expected = 1;
        int result = (int) sleepAnalysisResult.getResult();

        assertEquals(expected, result);
    }

    /*Тесты для проверки кол-ва бессонных ночей*/
    @Test
    public void testShouldBeReturn0WhenAllNightsHaveSleep() {
        List<SleepingSession> sleepingSessions = List.of(
                new SleepingSession("01.10.25 22:00;02.10.25 06:00;GOOD"), // ночь 01.10
                new SleepingSession("02.10.25 23:00;03.10.25 05:00;GOOD"), // ночь 02.10
                new SleepingSession("03.10.25 01:00;03.10.25 07:00;GOOD")  // ночь 03.10
        );

        SleepAnalysisResult sleepAnalysisResult = numberOfSleeplessNights.apply(sleepingSessions);

        int expected = 0;
        int result = (int) sleepAnalysisResult.getResult();

        assertEquals(expected, result);
    }

    @Test
    public void testShouldBeReturn20ForGivenData() {
        List<SleepingSession> sleepingSessions = List.of(
                new SleepingSession("01.10.25 23:15;02.10.25 07:30;GOOD"),
                new SleepingSession("02.10.25 23:50;03.10.25 06:40;NORMAL"),
                new SleepingSession("03.10.25 14:10;03.10.25 15:00;NORMAL"),
                new SleepingSession("03.10.25 23:40;04.10.25 08:00;BAD"),
                new SleepingSession("05.10.25 00:10;05.10.25 06:20;GOOD"),
                new SleepingSession("05.10.25 13:30;05.10.25 14:15;NORMAL"),
                new SleepingSession("06.10.25 22:30;07.10.25 05:50;GOOD"),
                new SleepingSession("07.10.25 23:45;08.10.25 06:30;GOOD"),
                new SleepingSession("08.10.25 23:50;09.10.25 07:10;GOOD"),
                new SleepingSession("10.10.25 13:00;10.10.25 14:30;NORMAL"),
                new SleepingSession("10.10.25 23:55;11.10.25 06:10;GOOD"),
                new SleepingSession("11.10.25 23:10;12.10.25 07:00;BAD"),
                new SleepingSession("30.10.25 23:50;31.10.25 06:30;GOOD")
        );

        SleepAnalysisResult sleepAnalysisResult = numberOfSleeplessNights.apply(sleepingSessions);

        int expected = 20;
        int result = (int) sleepAnalysisResult.getResult();

        assertEquals(expected, result); // или как ты получаешь int из результата
    }

    @Test
    public void testShouldBeReturnAllNightsWhenOnlyDaytimeSleeps() {
        List<SleepingSession> sleepingSessions = List.of(
                new SleepingSession("01.10.25 10:00;01.10.25 11:00;GOOD"),
                new SleepingSession("02.10.25 14:00;02.10.25 15:00;GOOD"),
                new SleepingSession("03.10.25 16:00;03.10.25 17:00;GOOD")
        );

        SleepAnalysisResult sleepAnalysisResult = numberOfSleeplessNights.apply(sleepingSessions);

        int expected = 3;
        int result = (int) sleepAnalysisResult.getResult();

        assertEquals(expected, result);
    }

    @Test
    public void testShouldBeCountSleepCrossingMidnight() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 23:30;02.10.25 00:30;GOOD")
        );

        SleepAnalysisResult sleepAnalysisResult = numberOfSleeplessNights.apply(sessions);

        int expected = 0;
        int result = (int) sleepAnalysisResult.getResult();
        assertEquals(expected, result);
    }

    /*Тесты для проверки хронотипа*/
    @Test
    public void testShouldBeReturnOwlWhenMostNightsAreOwlish() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 23:30;02.10.25 09:30;GOOD"),  // СОВА
                new SleepingSession("02.10.25 23:45;03.10.25 10:00;GOOD"),  // СОВА
                new SleepingSession("03.10.25 00:30;03.10.25 07:00;NORMAL") // ГОЛУБЬ
        );
        SleepAnalysisResult sleepAnalysisResult = classifyingUser.apply(sessions);

        String expected = "Сова";
        String result = sleepAnalysisResult.getResult().toString();
        assertEquals(expected, result);
    }

    @Test
    public void testShouldBeReturnLarkWhenMostNightsAreLark() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 21:00;02.10.25 06:30;GOOD"),  // ЖАВОРОНОК
                new SleepingSession("02.10.25 20:45;03.10.25 06:00;GOOD"),  // ЖАВОРОНОК
                new SleepingSession("03.10.25 22:30;04.10.25 07:30;NORMAL") // ГОЛУБЬ
        );
        SleepAnalysisResult sleepAnalysisResult = classifyingUser.apply(sessions);

        String expected = "Жаворонок";
        String result = sleepAnalysisResult.getResult().toString();

        assertEquals(expected, result);
    }

    @Test
    public void testShouldBeReturnDoveWhenOwlAndLarkHaveEqualCounts() {
        // 1 сова, 1 жаворонок, 0 голубей → ничья → голубь
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 23:30;02.10.25 09:30;GOOD"),  // СОВА
                new SleepingSession("02.10.25 21:00;03.10.25 06:30;GOOD")   // ЖАВОРОНОК
        );

        SleepAnalysisResult sleepAnalysisResult = classifyingUser.apply(sessions);

        String expected = "Голубь";
        String result = sleepAnalysisResult.getResult().toString();

        assertEquals(expected, result);
    }

    @Test
    public void testShouldBeReturnDoveWhenAllNightsAreDoves() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 22:30;02.10.25 07:30;GOOD"),  // ГОЛУБЬ (22:30 > 22:00)
                new SleepingSession("02.10.25 23:00;03.10.25 08:00;GOOD")   // ГОЛУБЬ (08:00 < 9:00)
        );

        SleepAnalysisResult sleepAnalysisResult = classifyingUser.apply(sessions);

        String expected = "Голубь";
        String result = sleepAnalysisResult.getResult().toString();

        assertEquals(expected, result);
    }

    @Test
    public void testShouldBeIgnoreDaytimeSessions() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 14:00;01.10.25 15:00;GOOD"), // дневной (игнорируется)
                new SleepingSession("01.10.25 23:30;02.10.25 09:30;GOOD"), // ночная СОВА
                new SleepingSession("02.10.25 13:00;02.10.25 14:00;GOOD")  // дневной (игнорируется)
        );

        SleepAnalysisResult sleepAnalysisResult = classifyingUser.apply(sessions);

        String expected = "Сова";
        String result = sleepAnalysisResult.getResult().toString();

        assertEquals(expected, result);
    }
}