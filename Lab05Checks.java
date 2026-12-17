import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Set;

public final class Lab05Checks {
    private Lab05Checks() {
    }

    public static void main(String[] args) throws Exception {
        checkBroadcastOrderAndDeliveryHandling();
        checkNotificationIsFormattedOnce();
        System.out.println("All lab-05 checks passed.");
    }

    private static void checkBroadcastOrderAndDeliveryHandling() {
        User anna = new User(
                "user-anna", "Анна", "anna@example.com", null,
                Set.of(EmailChannel.ID, SmsChannel.ID));
        User boris = new User(
                "user-boris", "Борис", "boris@example.com", "+7-900-123-45-67",
                Set.of(SmsChannel.ID, PushChannel.ID));
        List<User> users = List.of(anna, boris);
        EmailChannel email = new EmailChannel();
        SmsChannel sms = new SmsChannel();
        PushChannel push = new PushChannel();
        NotificationService service = new NotificationService();

        String output = captureOutput(() -> {
            service.broadcast(
                    users, new ClassroomChangeNotification("304"), List.of(email, sms));
            service.broadcast(
                    users,
                    new DeadlineReminderNotification("Лабораторная № 5", "13 ноября"),
                    List.of(email, sms, push));
        });

        String expected = String.join(System.lineSeparator(),
                "Email доставлено Анна <anna@example.com>: "
                        + "Изменение аудитории: Пара перенесена в аудиторию 304",
                "Ошибка доставки SMS Анна: У пользователя Анна отсутствует номер телефона.",
                "Пропущено: Email для Борис (канал отключён).",
                "SMS доставлено Борис <+7-900-123-45-67>: "
                        + "Изменение аудитории: Пара перенесена в аудиторию 304",
                "Email доставлено Анна <anna@example.com>: "
                        + "Напоминание о сроке сдачи: Лабораторная № 5 — до 13 ноября",
                "Ошибка доставки SMS Анна: У пользователя Анна отсутствует номер телефона.",
                "Пропущено: Push для Анна (канал отключён).",
                "Пропущено: Email для Борис (канал отключён).",
                "SMS доставлено Борис <+7-900-123-45-67>: "
                        + "Напоминание о сроке сдачи: Лабораторная № 5 — до 13 ноября",
                "Push доставлено Борис (ID user-boris): "
                        + "Напоминание о сроке сдачи: Лабораторная № 5 — до 13 ноября",
                "");
        check(expected.equals(output), "Broadcast output differs from the expected order.");
    }

    private static void checkNotificationIsFormattedOnce() {
        CountingNotification notification = new CountingNotification();
        User user = new User("user", "Имя", null, null, Set.of());

        captureOutput(() -> new NotificationService().broadcast(
                List.of(user), notification, List.of(new EmailChannel(), new SmsChannel())));

        check(notification.formatBodyCalls == 1, "Notification body must be formatted once.");
    }

    private static String captureOutput(Runnable action) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream capturedOut = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(capturedOut);
            action.run();
        } finally {
            System.setOut(originalOut);
        }
        return output.toString(StandardCharsets.UTF_8);
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static final class CountingNotification extends Notification {
        private int formatBodyCalls;

        private CountingNotification() {
            super("Проверка");
        }

        @Override
        protected String formatBody() {
            formatBodyCalls++;
            return "Тест";
        }
    }
}
