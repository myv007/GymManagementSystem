package model.facility;

/** @author Astley Jorge (22408194) */
public class SaunaBooking extends FacilityBooking {

    private static final double FLAT_PRICE = 12;

    public SaunaBooking(String memberName, int startHour, int hours) throws FacilityException {
        super(memberName, startHour, hours);
    }

    // The sauna has a shorter limit than the other bookings
    @Override
    public void setHours(int hours) throws FacilityException {
        if (hours > 2) {
            throw new FacilityException("Sauna bookings can be at most 2 hours.");
        }
        super.setHours(hours);
    }

    @Override
    public double calculateCost() {
        return FLAT_PRICE;
    }

    @Override
    public String getType() {
        return "Sauna";
    }

    @Override
    public String toCsvLine() {
        return "SAUNA," + getMemberName() + "," + getStartHour() + "," + getHours();
    }
}
