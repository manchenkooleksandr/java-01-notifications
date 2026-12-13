package ua.kpi.comsys.dop;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class NotificationProcessorTest {
    private final NotificationProcessor processor = new NotificationProcessor();

    @Test
    void formatsTextWithoutChangingItsContents() {
        var msg = new TextMsg("Олена", "Готово на 100%\nДругий рядок.");
        assertEquals("Notification: TEXT\nFrom: Олена\nMessage: Готово на 100%\nДругий рядок.",
                processor.process(msg));
    }

    @Test
    void formatsImageWithSizeInKb() {
        assertEquals("Notification: IMAGE\nFrom: Alex\nURL: https://example.org/img (1 KB)",
                processor.process(new ImageMsg("Alex", "https://example.org/img", 1)));
    }

    @Test
    void formatsAudioWithDurationInSeconds() {
        assertEquals("Notification: AUDIO\nFrom: Alex\nDuration: 15 seconds",
                processor.process(new AudioMsg("Alex", 15)));
    }

    @Test
    void rejectsMissingNotificationWithSpecifiedMessage() {
        var error = assertThrows(IllegalArgumentException.class, () -> processor.process(null));
        assertEquals("Notification cannot be null", error.getMessage());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"  ", "\t\n"})
    void rejectsMissingOrBlankFields(String invalid) {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new TextMsg(invalid, "ok")),
                () -> assertThrows(IllegalArgumentException.class, () -> new TextMsg("Alex", invalid)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ImageMsg(invalid, "img", 1)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ImageMsg("Alex", invalid, 1)),
                () -> assertThrows(IllegalArgumentException.class, () -> new AudioMsg(invalid, 1)));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    void rejectsNonPositiveSizeAndDuration(int invalid) {
        assertThrows(IllegalArgumentException.class, () -> new ImageMsg("Alex", "img", invalid));
        assertThrows(IllegalArgumentException.class, () -> new AudioMsg("Alex", invalid));
    }
}
