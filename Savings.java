package firstbankuganda.bankaccountform;

public class Savings extends Account {

    public Savings(String branch, double deposit) {
        super("Savings", branch, deposit);
    }

    @Override
    public double getMinimumDeposit() {
        return 50000;
    }
}