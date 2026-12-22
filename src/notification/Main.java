package notification;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Set;

public final class Main {
    private static final int DUE_YEAR = 2026;
    private static final int DUE_DAY = 13;
    private static final LocalDate DUE_DATE = LocalDate.of(DUE_YEAR, Month.NOVEMBER, DUE_DAY);

    private Main() {
    }

    public static void main(String[] arguments) {
        NotificationChannel email = new EmailChannel();
        NotificationChannel sms = new SmsChannel();
        NotificationChannel push = new PushChannel();
        User anna = new User("anna", "Анна", "anna@uni.ru", null,
                Set.of(email.id(), sms.id()));
        User boris = new User("boris", "Борис", "boris@example.com", "+70000000000",
                Set.of(sms.id(), push.id()));

        List<User> users = List.of(anna, boris);
        NotificationService service = new NotificationService();

        System.out.println("Первая рассылка");
        service.broadcast(
                users,
                new ClassroomChangeNotification("Перенос пары", "304"),
                List.of(email, sms));
        System.out.println();
        System.out.println("Вторая рассылка");
        service.broadcast(
                users,
                new DeadlineReminderNotification("Лабораторная № 5", DUE_DATE),
                List.of(email, sms, push));
    }
}
