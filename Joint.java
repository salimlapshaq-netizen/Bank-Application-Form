package firstbankuganda.bankaccountform;

public class Joint extends Account {

    public Joint(String branch, double deposit) {
        super("Joint", branch, deposit);
    }

    @Override
    public double getMinimumDeposit() {
        return 100000;
    }
}