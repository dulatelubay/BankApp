public class CheckingAccount extends Account {
    public CheckingAccount(String id) {
        super(id);
    }
    @Override
    public String getAccountType() {
        return "CheckingAccount";

    }
}
