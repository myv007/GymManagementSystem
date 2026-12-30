package model.membership;

/** @author Mohamed Abdelrahman (22412815) */
public class MonthlyPlan extends Membership {

    private int months;

    public MonthlyPlan(String memberName, double price, int months) throws MembershipException {
        super(memberName, price);
        setMonths(months);
    }

    public void setMonths(int months) throws MembershipException {
        if (months < 1 || months > 24) {
            throw new MembershipException("Months must be between 1 and 24.");
        }
        this.months = months;
    }

    @Override
    public int getQuantity() {
        return months;
    }

    @Override
    public double calculateFee() {
        return getPrice() * months;
    }

    @Override
    public String getType() {
        return "Monthly";
    }

    @Override
    public String toCsvLine() {
        return "MONTHLY," + getMemberName() + "," + getPrice() + "," + months;
    }
}
