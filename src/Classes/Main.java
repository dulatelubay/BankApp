package Classes;
import Additions.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InsufficientFundsException {
        Transaction ts = new Transaction(TransactionType.DEPOSIT,1000);
        System.out.println(ts);
    }
}