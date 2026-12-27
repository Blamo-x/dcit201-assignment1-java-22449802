// Name: Kwame Oheneba Agyabinti Appiah
// Student ID: 22449802
// Question 3

public class PayrollTest {
    public static void main(String[] args) {

        Employee[] staff = {
                new Employee("Ama", "S001", 5000),
                new HourlyEmployee("Kojo", "S002", 25, 180),
                new CommissionEmployee("Esi", "S003", 2000, 10000, 0.05),
                new Intern("Yaw", "S004")
        };

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println(Payroll.describe(e));
        }

        System.out.printf("Total payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.printf("Kojo's 10%% bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[1]));

        System.out.printf("Kojo's 15%% bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[1], 15));

        HourlyEmployee regular = new HourlyEmployee("Akua", "S005", 25, 160);

        System.out.printf("Pay at 160 hours: GHS %.2f%n",
                regular.calculatePay());

        try {
            new HourlyEmployee("Kofi", "S006", 25, -5);
            System.out.println("FAIL: negative hours accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}