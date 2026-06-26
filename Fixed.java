package firstbankuganda.bankaccountform;

public class Fixed extends Account {

    public Fixed(String branch, double deposit) {
        super("Fixed Deposit", branch, deposit);
    }

    @Override
    public double getMinimumDeposit() {
        return 1000000;
    }
}