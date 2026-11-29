public class SavingsAccount extends Account {
    private final double interestRate;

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
    public String toString() {
        return super.toString() + String.format(" (ставка %.1f%%)",interestRate);
    }
}
