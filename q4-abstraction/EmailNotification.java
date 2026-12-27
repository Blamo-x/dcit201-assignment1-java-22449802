// Name: Appiah Kwame Oheneba Agyabinti
// Student ID: 22449802
// Question 4

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String email = getRecipient();

        if (email == null) {
            return false;
        }

        int at = email.indexOf('@');

        return at >= 0 && email.indexOf('.', at + 1) >= 0;
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}