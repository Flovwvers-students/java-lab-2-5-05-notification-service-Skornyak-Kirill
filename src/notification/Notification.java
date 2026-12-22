package notification;

import java.util.Objects;

public abstract class Notification {
    private final String title;

    protected Notification(String title) {
        this.title = Objects.requireNonNull(title, "title");

        if (title.isBlank()) {
            throw new IllegalArgumentException("Заголовок не должен быть пустым.");
        }

    }

    public final String format() {
        return title + ": " + formatBody();
    }

    protected abstract String formatBody();
}
