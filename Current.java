package firstbankuganda.bankaccountform;

public class Current extends Account {

    public Current(String branch, double deposit) {
        super("Current", branch, deposit);
    }

    @Override
    public double getMinimumDeposit() {
        return 200000;
    }
}