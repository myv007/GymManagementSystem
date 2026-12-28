package model.facility;

/** @author Astley Jorge (22408194) */
public class CourtBooking extends FacilityBooking {

    private static final double HOURLY_RATE = 15;

    private int courtNumber;

    public CourtBooking(String memberName, int startHour, int hours, int courtNumber)
            throws FacilityException {
        super(memberName, startHour, hours);
        setCourtNumber(courtNumber);
    }

    public int getCourtNumber() {
        return courtNumber;
    }

    public void setCourtNumber(int courtNumber) throws FacilityException {
        if (courtNumber < 1 || courtNumber > 4) {
            throw new FacilityException("Court number must be between 1 and 4.");
        }
        this.courtNumber = courtNumber;
    }

    @Override
    public double calculateCost() {
        double cost = HOURLY_RATE * getHours();
        if (getStartHour() >= 17 && getStartHour() <= 21) {
            cost = cost * 1.3;   // 30% extra in the evening
        }
        return cost;
    }

    @Override
    public String getType() {
        return "Court";
    }

    @Override
    public String toCsvLine() {
        return "COURT," + getMemberName() + "," + getStartHour() + "," + getHours()
                + "," + courtNumber;
    }
}
