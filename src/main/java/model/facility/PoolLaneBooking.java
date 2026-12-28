package model.facility;

/** @author Astley Jorge (22408194) */
public class PoolLaneBooking extends FacilityBooking {

    private static final double HOURLY_RATE = 8;

    private int lanes;

    public PoolLaneBooking(String memberName, int startHour, int hours, int lanes)
            throws FacilityException {
        super(memberName, startHour, hours);
        setLanes(lanes);
    }

    public int getLanes() {
        return lanes;
    }

    public void setLanes(int lanes) throws FacilityException {
        if (lanes < 1 || lanes > 3) {
            throw new FacilityException("Lanes must be between 1 and 3.");
        }
        this.lanes = lanes;
    }

    @Override
    public double calculateCost() {
        return HOURLY_RATE * getHours() * lanes;
    }

    @Override
    public String getType() {
        return "Pool lane";
    }

    @Override
    public String toCsvLine() {
        return "POOL," + getMemberName() + "," + getStartHour() + "," + getHours()
                + "," + lanes;
    }
}
