// Name : Appiah Kwame Oheneba Agyabinti
// Student ID: 22449802
// Question 1 - Encapsulation.

public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin){
        this.ownerName = ownerName;
        if(phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")){
            throw new IllegalArgumentException("Invalid Phone Number");
        }
        this.phoneNumber = phoneNumber;
        if(pin == null || !pin.matches("[0-9]{4}")){
            throw new IllegalArgumentException("Invalid pin");
        }
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }
}
