package lab_interface;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Payable> accountsPayable = new ArrayList<>();

        accountsPayable.add(new SalariedEmployee("Alice Smith", "E001", 1200.00));
        accountsPayable.add(new Invoice("Widget-99", 5, 20.00));
        accountsPayable.add(new SalariedEmployee("Bob Jones", "E002", 1500.00));
        accountsPayable.add(new Invoice("Hammer-01", 2, 15.50));

        System.out.println("Processing Payments:\n---------------------");

        for (Payable item : accountsPayable) {
            System.out.printf("Payment due: $%.2f%n", item.getPaymentAmount());
        }
    }
}