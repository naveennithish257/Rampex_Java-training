package Day19;

import java.util.HashMap;

public class rbi {

    HashMap<String, Double> interestRates = new HashMap<>();

    // Add bank and interest rate
    public void addBank(String bankName, double rate) {
        interestRates.put(bankName, rate);
    }

    // Display all banks
    public void displayBanks() {
        for (String bank : interestRates.keySet()) {
            System.out.println(bank + " -> " + interestRates.get(bank) + "%");
        }
    }

    public static void main(String[] args) {

        rbi rbi1 = new rbi();

        rbi1.addBank("SBI", 6.5);
        rbi1.addBank("HDFC", 7.0);
        rbi1.addBank("ICICI", 6.8);
        rbi1.addBank("Axis", 7.2);

        rbi1.displayBanks();
    }
}