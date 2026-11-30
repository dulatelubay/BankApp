//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SavingsAccount s1 = new SavingsAccount("0000000000000000002", 5);
        s1.deposit(1000);
        System.out.println(s1.addInterest()); // ждём 1050.0

        SavingsAccount s2 = new SavingsAccount("0000000000000000003", 5);
        System.out.println(s2.addInterest()); // ждём 0.0, без ошибки

        CheckingAccount c1 =new CheckingAccount("0000000000000000006");

        System.out.println(s1.calculateFee(1000));
        System.out.println(s2.calculateFee(1000));
        System.out.println(c1.calculateFee(1000));

        FeeCalculator fee = new CheckingAccount("0000000000000000007");
        System.out.println(fee.calculateFee(1000));
        FeeCalculator fee2 = new SavingsAccount("0000000000000000008",9);
        System.out.println(fee2.calculateFee(1000));


        s1.withdraw(100);
        System.out.println(s1);
        System.out.println(s2);
        Account bk = new CheckingAccount("0000000000000000004");

        System.out.println(bk.getAccountType());
        Account bk2 = new SavingsAccount("0000000000000000005", 5);
        System.out.println(bk2.getAccountType());
    }
}