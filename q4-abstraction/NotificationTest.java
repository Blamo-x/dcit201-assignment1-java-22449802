// Name: Appiah Kwame Oheneba Agyabinti
// Student ID: 22449802
// Question 4

public class NotificationTest {
    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        String longMessage = "The exam venue has changed to Room 12. "
                + "Please arrive at least 30 minutes before the exam starts. "
                + "Bring your student ID and check your seat number on the notice board outside the room.";

        service.add(new SmsNotification("0241234567", "Class starts at 9 am."));

        service.add(new EmailNotification("ama@example.com", "Results are out."));

        service.add(new PushNotification("tok_12345678", "New lecture slides available."));

        service.add(new SmsNotification("1241234567", "Test message"));

        service.add(new EmailNotification("ama.smith@example", "Test message"));

        service.add(new PushNotification("tok_123", "Test message"));

        service.add(new SmsNotification("0559876543", longMessage));

        System.out.println("SEND TEST");

        double total = service.sendAll();

        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println("SCHEDULE TEST");

        service.scheduleAll("2027-01-05 08:00");
    }
}