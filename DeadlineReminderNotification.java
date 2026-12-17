public final class DeadlineReminderNotification extends Notification {
    private final String assignmentName;
    private final String dueDate;

    public DeadlineReminderNotification(String assignmentName, String dueDate) {
        super("Напоминание о сроке сдачи");
        if (assignmentName == null || assignmentName.isBlank()) {
            throw new IllegalArgumentException("Название работы не должно быть пустым.");
        }
        if (dueDate == null || dueDate.isBlank()) {
            throw new IllegalArgumentException("Дата сдачи не должна быть пустой.");
        }
        this.assignmentName = assignmentName;
        this.dueDate = dueDate;
    }

    @Override
    protected String formatBody() {
        return assignmentName + " — до " + dueDate;
    }
}
