package Classes;
import Additions.*;
public class CheckingAccount extends Account implements FeeCalculator {
    private static final double FEE_RATE = 0.01;
    public CheckingAccount(String id) {
        super(id);
    }
    @Override
    public String getAccountType() {
        return "Текущий счет";

    }
    @Override
    public double calculateFee(double amount) {
        return amount * FEE_RATE;
    }
}
