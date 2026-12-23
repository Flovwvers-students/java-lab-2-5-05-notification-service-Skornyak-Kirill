package notification;

public final class ClassroomChangeNotification extends Notification {
    private final String classroomNumber;

    public ClassroomChangeNotification(String title, String classroomNumber) {
        super(title);

        if (classroomNumber == null || classroomNumber.isBlank()) {
            throw new IllegalArgumentException("Номер аудитории не должен быть пустым.");
        }

        this.classroomNumber = classroomNumber;
    }

    @Override
    protected String formatBody() {
        return "Пара перенесена в аудиторию " + classroomNumber;
    }
}
