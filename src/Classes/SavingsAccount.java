package Classes;
import Additions.*;
public class SavingsAccount extends Account implements FeeCalculator {
    private final double interestRate;
    private static final double FEE_RATE = 0.02;
    public SavingsAccount(String id , double interestRate) {
        super(id);
        this.interestRate = interestRate;
    }
    public double addInterest() {
        double interest = getBalance() * interestRate / 100;
        if (interest <= 0) {
            return getBalance();
        }
        return deposit(interest);
    }

    @Override
    public String getAccountType() {
        return "Накопительный";
    }

    @Override
    public double calculateFee(double amount){
        return amount * FEE_RATE;
    }
    @Override
    public String toString() {
        return super.toString() + String.format(" (ставка %.1f%%)",interestRate);
    }
}
