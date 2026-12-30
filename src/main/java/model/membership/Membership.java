package model.membership;

import interfaces.Billable;

/** @author Mohamed Abdelrahman (22412815) */
public abstract class Membership implements Billable {

    private String memberName;
    private double price;

    public Membership(String memberName, double price) throws MembershipException {
        setMemberName(memberName);
        setPrice(price);
    }

    public abstract double calculateFee();

    public abstract String getType();

    // Months or visits, shown in the table
    public abstract int getQuantity();

    public abstract String toCsvLine();

    // Makes an object from one line of membership.csv
    public static Membership fromCsvLine(String line) throws MembershipException {
        String[] parts = line.split(",");
        String type = parts[0];
        String name = parts[1];
        double price = Double.parseDouble(parts[2]);

        if (type.equals("MONTHLY")) {
            return new MonthlyPlan(name, price, Integer.parseInt(parts[3]));
        }
        if (type.equals("ANNUAL")) {
            return new AnnualPlan(name, price);
        }
        if (type.equals("VISIT")) {
            return new PayPerVisitPlan(name, price, Integer.parseInt(parts[3]));
        }
        throw new MembershipException("Unknown plan type: " + type);
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) throws MembershipException {
        if (memberName == null || memberName.trim().isEmpty()) {
            throw new MembershipException("Member name cannot be empty.");
        }
        if (memberName.contains(",")) {
            throw new MembershipException("Member name cannot contain a comma.");
        }
        this.memberName = memberName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) throws MembershipException {
        if (!(price > 0 && price <= 100000)) {
            throw new MembershipException("Price must be above 0 and at most 100000.");
        }
        this.price = price;
    }

    // From the Billable interface
    @Override
    public double getAmount() {
        return calculateFee();
    }

    @Override
    public String getBillTo() {
        return memberName;
    }
}
