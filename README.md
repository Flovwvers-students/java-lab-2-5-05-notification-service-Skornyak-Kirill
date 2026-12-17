# Лабораторная №5 — сервис рассылки уведомлений

## Реализация

- `Notification` хранит заголовок и форматирует его вместе с телом, которое задают `ClassroomChangeNotification` и `DeadlineReminderNotification`.
- `User` хранит контакты и неизменяемый набор разрешённых каналов.
- `EmailChannel`, `SmsChannel` и `PushChannel` выводят имитацию доставки в консоль. При отсутствии email или телефона они выбрасывают проверяемое `NotificationDeliveryException`.
- `NotificationService` форматирует уведомление один раз, обходит пользователей и каналы в заданном порядке, пропускает запрещённые каналы и продолжает рассылку после ошибки доставки.
- `Main` демонстрирует изменение аудитории и напоминание о сроке сдачи для Анны и Бориса.

## Сборка и запуск

Команды выполнять в PowerShell из каталога `lab-05`:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -encoding UTF-8 -Xlint:all -d out *.java
java -cp out Lab05Checks
java -cp out Main
```

Для очистки результатов:

```powershell
Remove-Item -Recurse -Force out
```

`Lab05Checks` проверяет порядок доставки и пропусков, обработку отсутствующего контакта без остановки рассылки и однократное форматирование уведомления.
