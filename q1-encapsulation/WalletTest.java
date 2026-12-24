// Name: Appiah Kwame Oheneba Agyabinti
// Student ID: 22449802
// Question 1 - Encapsulation

public class WalletTest {
    public static void main(String[] args) {

        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Appiah", "0559876543", "5678");

        System.out.println("INITIAL WALLETS");
        System.out.println(ama);
        System.out.println(kwame);

        System.out.println("\nDEPOSIT TESTS");
        System.out.println("Valid deposit: " + ama.deposit(8000));
        System.out.println("Negative deposit: " + ama.deposit(-100));
        System.out.println("Zero deposit: " + ama.deposit(0));

        System.out.println("\nWITHDRAWAL TESTS");
        System.out.println("Wrong PIN: " + ama.withdraw(500, "9999"));
        System.out.println("Valid withdrawal: " + ama.withdraw(1000, "1234"));
        System.out.println("Negative withdrawal: " + ama.withdraw(-50, "1234"));
        System.out.println("Zero withdrawal: " + ama.withdraw(0, "1234"));
        System.out.println("Insufficient balance: " + kwame.withdraw(100, "5678"));

        System.out.println("\nTRANSFER TESTS");
        System.out.println("Valid transfer: " + ama.transfer(kwame, 1500, "1234"));
        System.out.println("Self transfer: " + ama.transfer(ama, 100, "1234"));
        System.out.println("Null receiver: " + ama.transfer(null, 100, "1234"));
        System.out.println("Wrong PIN: " + ama.transfer(kwame, 200, "9999"));
        System.out.println("Daily limit exceeded: " + ama.withdraw(3000, "1234"));

        System.out.println("\nPIN CHANGE TESTS");
        System.out.println("Wrong old PIN: " + ama.changePin("9999", "4321"));
        System.out.println("Invalid new PIN: " + ama.changePin("1234", "12"));
        System.out.println("Valid PIN change: " + ama.changePin("1234", "4321"));
        System.out.println("Using old PIN: " + ama.withdraw(100, "1234"));
        System.out.println("Using new PIN: " + ama.withdraw(100, "4321"));

        System.out.println("\nINVALID WALLET TESTS");

        try {
            new MoMoWallet("Kojo", "1241234567", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            new MoMoWallet("Kojo", "0241234567", "12AB");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nWALLET DETAILS");
        System.out.println("Owner: " + ama.getOwnerName());
        System.out.println("Phone: " + ama.getPhoneNumber());
        System.out.println("Masked phone: " + ama.getMaskedPhone());
        System.out.println("Balance: " + ama.getBalance());

        System.out.println("\nTRANSACTION COUNTS");
        System.out.println("Ama: " + ama.getTransactionCount());
        System.out.println("Kwame: " + kwame.getTransactionCount());

        System.out.println("\nFINAL WALLETS");
        System.out.println(ama);
        System.out.println(kwame);
    }
}