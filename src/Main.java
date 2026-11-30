import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InsufficientFundsException {
        Account ac = new CheckingAccount("1");
        ac.deposit(1000);
        ac.deposit(-1000);
    }
}