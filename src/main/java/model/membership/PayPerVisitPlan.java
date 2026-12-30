package model.membership;

/** @author Mohamed Abdelrahman (22412815) */
public class PayPerVisitPlan extends Membership {

    private int visits;

    public PayPerVisitPlan(String memberName, double price, int visits) throws MembershipException {
        super(memberName, price);
        setVisits(visits);
    }

    public void setVisits(int visits) throws MembershipException {
        if (visits < 1 || visits > 365) {
            throw new MembershipException("Visits must be between 1 and 365.");
        }
        this.visits = visits;
    }

    @Override
    public int getQuantity() {
        return visits;
    }

    @Override
    public double calculateFee() {
        return getPrice() * visits;
    }

    @Override
    public String getType() {
        return "Pay-per-visit";
    }

    @Override
    public String toCsvLine() {
        return "VISIT," + getMemberName() + "," + getPrice() + "," + visits;
    }
}
