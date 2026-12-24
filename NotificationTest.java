public class NotificationTest {

    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new EmailNotification("ama@example.com", "Your exam timetable is ready."));
        service.add(new PushNotification("tok_abc12345", "Library closes at 6 pm today."));
        service.add(new SmsNotification("12345", "This number is invalid."));
        service.add(new SmsNotification("0209876543",
                "Reminder: course registration closes on Friday. ".repeat(4)));

        double total = service.sendAll();
        System.out.printf("%nTotal cost: GHS %.2f%n%n", total);

        service.scheduleAll("2027-01-11 08:00");
    }
}
