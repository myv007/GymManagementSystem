package model.membership;

/** @author Mohamed Abdelrahman (22412815) */
public class AnnualPlan extends Membership {

    // price is the monthly price
    public AnnualPlan(String memberName, double price) throws MembershipException {
        super(memberName, price);
    }

    @Override
    public int getQuantity() {
        return 12;
    }

    @Override
    public double calculateFee() {
        return getPrice() * 12 * 0.8;   // 20% off
    }

    @Override
    public String getType() {
        return "Annual";
    }

    @Override
    public String toCsvLine() {
        return "ANNUAL," + getMemberName() + "," + getPrice();
    }
}
