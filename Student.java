package firstbankuganda.bankaccountform;

public class Student extends Account {

    public Student(String branch, double deposit) {
        super("Student", branch, deposit);
    }

    @Override
    public double getMinimumDeposit() {
        return 10000;
    }
}