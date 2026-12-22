package notification;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class NotificationChecks {
    private static final int SINGLE_FORMAT_CALL = 1;

    private NotificationChecks() {
    }

    public static void main(String[] arguments) {
        checkMainOutput();
        checkMissingContactsAndContinuedDelivery();
        System.out.println("Все проверки NotificationService пройдены.");
    }

    private static void checkMainOutput() {
        List<String> expected = List.of(
                "Первая рассылка",
                "Анна, Email — Доставлено (anna@uni.ru): Перенос пары: Пара перенесена в аудиторию 304",
                "Анна, SMS — Ошибка доставки: У пользователя Анна отсутствует номер телефона.",
                "Борис, Email — Пропущено",
                "Борис, SMS — Доставлено (+70000000000): Перенос пары: Пара перенесена в аудиторию 304",
                "",
                "Вторая рассылка",
                "Анна, Email — Доставлено (anna@uni.ru): Напоминание: Срок сдачи работы „Лабораторная № 5“ — 13 ноября",
                "Анна, SMS — Ошибка доставки: У пользователя Анна отсутствует номер телефона.",
                "Анна, Push — Пропущено",
                "Борис, Email — Пропущено",
                "Борис, SMS — Доставлено (+70000000000): Напоминание: Срок сдачи работы „Лабораторная № 5“ — 13 ноября",
                "Борис, Push — Доставлено (boris): Напоминание: Срок сдачи работы „Лабораторная № 5“ — 13 ноября");
        check(capture(() -> Main.main(new String[0])).equals(expected),
                "Содержимое и порядок двух рассылок Main");
    }

    private static void checkMissingContactsAndContinuedDelivery() {
        String missingUserId = null;
        String missingUserName = "Без контактов";
        String missingUserEmail = " ";
        String missingUserPhone = null;
        Set<String> enabledChannels =
                new HashSet<>(Set.of(EmailChannel.ID, SmsChannel.ID, PushChannel.ID));
        User missing = new User(
                missingUserId, missingUserName, missingUserEmail, missingUserPhone, enabledChannels);
        enabledChannels.clear();
        String readyUserId = "ready";
        String readyUserName = "С контактом";
        String missingReadyUserEmail = null;
        String missingReadyUserPhone = null;
        Set<String> readyUserChannels = Set.of(SmsChannel.ID, PushChannel.ID);
        User ready = new User(readyUserId, readyUserName, missingReadyUserEmail,
                missingReadyUserPhone, readyUserChannels);
        CountingNotification notification = new CountingNotification();
        NotificationService service = new NotificationService();
        NotificationChannel email = new EmailChannel();
        NotificationChannel sms = new SmsChannel();
        NotificationChannel push = new PushChannel();
        List<NotificationChannel> channels = List.of(email, sms, push);
        List<String> expected = List.of(
                "Без контактов, Email — Ошибка доставки: У пользователя Без контактов отсутствует email.",
                "Без контактов, SMS — Ошибка доставки: У пользователя Без контактов отсутствует номер телефона.",
                "Без контактов, Push — Ошибка доставки: У пользователя Без контактов отсутствует ID.",
                "С контактом, Email — Пропущено",
                "С контактом, SMS — Ошибка доставки: У пользователя С контактом отсутствует номер телефона.",
                "С контактом, Push — Доставлено (ready): Проверка: Тест");
        List<String> actual =
                capture(() -> service.broadcast(List.of(missing, ready), notification, channels));
        check(actual.equals(expected),
                "Ожидалось: " + expected + System.lineSeparator() + "Фактически: " + actual);
        check(notification.formatBodyCalls == SINGLE_FORMAT_CALL,
                "Уведомление форматируется один раз на рассылку");
    }

    private static List<String> capture(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();

        try (PrintStream output = new PrintStream(bytes, false, StandardCharsets.UTF_8)) {
            System.setOut(output);
            action.run();
        } finally {
            System.setOut(original);
        }

        return bytes.toString(StandardCharsets.UTF_8).lines().toList();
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
