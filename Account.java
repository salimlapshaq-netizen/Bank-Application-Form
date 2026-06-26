package firstbankuganda.bankaccountform;

public abstract class Account {

    protected String accountType;
    protected String branch;
    protected double deposit;

    public Account(String accountType, String branch, double deposit) {
        this.accountType = accountType;
        this.branch = branch;
        this.deposit = deposit;
    }

    public String getAccountType() {
        return accountType;
    }

    public String getBranch() {
        return branch;
    }

    public double getDeposit() {
        return deposit;
    }

    public abstract double getMinimumDeposit();
}