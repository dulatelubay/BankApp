public abstract class Account {
    private final String id;
    private double balance;

    public Account(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
    public double getBalance() {
        return balance;
    }
    public double deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть больше 0, получено: " + amount);
        }
        balance += amount;
        return balance;
    }
    public double withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть больше 0, получено: " + amount);
        }
        if (amount > balance) {
            throw new IllegalStateException("Недостаточно средств: баланс " + balance + ", запрошено " + amount);
        }
        balance -= amount;
        return balance;
    }

    public abstract String getAccountType();

    @Override
    public String toString(){
        return id+ ": " + balance;
    }
}
