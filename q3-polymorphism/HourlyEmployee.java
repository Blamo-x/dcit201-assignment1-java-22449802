// Name: Kwame Oheneba Agyabinti Appiah
// Student ID: 22449802
// Question 3

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);

        if (hoursWorked < 0) {
            throw new IllegalArgumentException("Hours cannot be negative");
        }

        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }

        double overtime = hoursWorked - 160;
        return 160 * hourlyRate + overtime * hourlyRate * 1.5;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}