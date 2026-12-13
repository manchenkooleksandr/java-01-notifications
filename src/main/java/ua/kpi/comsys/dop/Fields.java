package ua.kpi.comsys.dop;

final class Fields {
    private Fields() {}

    static void requireText(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + " cannot be null or blank");
        }
    }
}
