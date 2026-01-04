package ru.yandex.practicum.sleeptracker;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SleepingSession implements Comparable<SleepingSession> {
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");
    private LocalDateTime fallingAsleep;
    private LocalDateTime wakingUp;
    private SleepStatus status;
    private Duration sessionDuration;

    public SleepingSession(String sleepSession) {
        String[] result = sleepSession.split(";");
        this.fallingAsleep = LocalDateTime.parse(result[0], DATE_TIME_FORMATTER);
        this.wakingUp = LocalDateTime.parse(result[1], DATE_TIME_FORMATTER);
        this.status = SleepStatus.valueOf(result[2]);
        this.sessionDuration = Duration.between(fallingAsleep, wakingUp);
    }

    public LocalDateTime getFallingAsleep() {
        return fallingAsleep;
    }

    public LocalDateTime getWakingUp() {
        return wakingUp;
    }

    public SleepStatus getStatus() {
        return status;
    }

    public Duration getSessionDuration() {
        return sessionDuration;
    }

    @Override
    public int compareTo(SleepingSession o) {
        return (int) this.sessionDuration.toMinutes() - (int) o.sessionDuration.toMinutes();
    }

    @Override
    public String toString() {
        return "SleepingSession{" +
                "fallingAsleep=" + fallingAsleep +
                ", wakingUp=" + wakingUp +
                ", status=" + status +
                ", sessionDuration=" + sessionDuration +
                '}';
    }
}
