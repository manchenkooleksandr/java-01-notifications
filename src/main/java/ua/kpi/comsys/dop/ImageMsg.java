package ua.kpi.comsys.dop;

public record ImageMsg(String sender, String url, int sizeKb) implements Notification {
    public ImageMsg {
        Fields.requireText(sender, "sender");
        Fields.requireText(url, "url");
        if (sizeKb <= 0) {
            throw new IllegalArgumentException("sizeKb must be positive");
        }
    }
}
