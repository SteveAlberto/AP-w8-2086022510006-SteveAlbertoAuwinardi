package lab_interface;

public class HourlySalariedEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlySalariedEmployee(String name, String id, double hourlyRate) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = 0;
    }

    public void addHoursWorked(double hours) {
        this.hoursWorked += hours;
    }

    @Override
    public double getPaymentAmount() {
        return hourlyRate * hoursWorked;
    }
}
