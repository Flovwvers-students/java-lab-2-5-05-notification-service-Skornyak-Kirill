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
        String annaId = "anna";
        String annaName = "Анна";
        String annaEmail = "anna@uni.ru";
        String annaPhone = null;
        Set<String> annaChannels = Set.of(email.id(), sms.id());
        User anna = new User(annaId, annaName, annaEmail, annaPhone, annaChannels);
        String borisId = "boris";
        String borisName = "Борис";
        String borisEmail = "boris@example.com";
        String borisPhone = "+70000000000";
        Set<String> borisChannels = Set.of(sms.id(), push.id());
        User boris = new User(borisId, borisName, borisEmail, borisPhone, borisChannels);

        List<User> users = List.of(anna, boris);
        NotificationService service = new NotificationService();
        String classroomChangeTitle = "Перенос пары";
        String classroomNumber = "304";

        System.out.println("Первая рассылка");
        service.broadcast(
                users,
                new ClassroomChangeNotification(classroomChangeTitle, classroomNumber),
                List.of(email, sms));
        System.out.println();
        System.out.println("Вторая рассылка");
        String assignmentName = "Лабораторная № 5";
        service.broadcast(
                users,
                new DeadlineReminderNotification(assignmentName, DUE_DATE),
                List.of(email, sms, push));
    }
}
