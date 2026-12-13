package ua.kpi.comsys.dop;

public record TextMsg(String sender, String text) implements Notification {
    public TextMsg {
        Fields.requireText(sender, "sender");
        Fields.requireText(text, "text");
    }
}
