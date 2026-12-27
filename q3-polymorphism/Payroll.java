// Name: Kwame Oheneba Agyabinti Appiah
// Student ID: 22449802
// Question 3

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;

        for (Employee e : staff) {
            total += e.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee hourly) {
            return e.getName() + " worked " + hourly.getHoursWorked() + " hours.";
        }

        if (e instanceof CommissionEmployee sales) {
            return String.format("%s sold GHS %.2f.",
                    e.getName(), sales.getSalesTotal());
        }

        return e.getName() + " is paid a fixed amount.";
    }
}