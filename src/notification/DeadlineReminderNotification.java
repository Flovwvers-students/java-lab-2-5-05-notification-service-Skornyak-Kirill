package notification;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Objects;

public final class DeadlineReminderNotification extends Notification {
    private static final DateTimeFormatter RUSSIAN_DATE =
            DateTimeFormatter.ofPattern("d MMMM", Locale.forLanguageTag("ru"));

    private final String assignmentName;
    private final LocalDate dueDate;

    public DeadlineReminderNotification(String assignmentName, LocalDate dueDate) {
        super("Напоминание");
        this.assignmentName = Objects.requireNonNull(assignmentName, "assignmentName");

        if (assignmentName.isBlank()) {
            throw new IllegalArgumentException("Название работы не должно быть пустым.");
        }

        this.dueDate = Objects.requireNonNull(dueDate, "dueDate");
    }

    @Override
    protected String formatBody() {
        return "Срок сдачи работы „" + assignmentName + "“ — " + dueDate.format(RUSSIAN_DATE);
    }
}
