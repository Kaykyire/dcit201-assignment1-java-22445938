
// Name: Owiredu Gabriel
// Student ID: 22445938
// Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification(
                "0241234567",
                "Your examination timetable is now available. Please check the student portal."));

        service.add(new EmailNotification(
                "gabriel@example.com",
                "Your academic registration has been confirmed."));

        service.add(new PushNotification(
                "tok_1234567890",
                "You have received a new notification."));

        service.add(new SmsNotification(
                "12345",
                "This notification has an invalid phone number."));

        service.add(new SmsNotification(
                "0551234567",
                "This is a very long SMS message designed to exceed one hundred and sixty characters so that the notification service can correctly calculate the cost of multiple SMS message parts."));

        System.out.println("SENDING NOTIFICATIONS");

        double totalCost = service.sendAll();

        System.out.printf("%nTOTAL NOTIFICATION COST: GHS %.2f%n",
                totalCost);

        System.out.println("\nSCHEDULING NOTIFICATIONS");

        service.scheduleAll("2026-12-25 09:00");
    }
}
