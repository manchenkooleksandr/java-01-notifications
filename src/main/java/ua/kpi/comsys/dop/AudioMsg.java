package ua.kpi.comsys.dop;

public record AudioMsg(String sender, int durationSeconds) implements Notification {
    public AudioMsg {
        Fields.requireText(sender, "sender");
        if (durationSeconds <= 0) {
            throw new IllegalArgumentException("durationSeconds must be positive");
        }
    }
}
