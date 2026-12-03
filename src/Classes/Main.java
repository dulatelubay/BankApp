package Classes;
import Additions.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InsufficientFundsException {
        Transaction ts = new Transaction(TransactionType.DEPOSIT,1000);
        System.out.println(ts);

        CheckingAccount acc = new CheckingAccount("1");
        acc.deposit(1000);
        try {
            acc.withdraw(300);
            acc.withdraw(5000);
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
        for (Transaction t : acc.getTransactions()) {
            System.out.println(t);
        }
    }
}