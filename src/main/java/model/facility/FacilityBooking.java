package model.facility;

import interfaces.Billable;

/** @author Astley Jorge (22408194) */
public abstract class FacilityBooking implements Billable {

    private String memberName;
    private int startHour;
    private int hours;

    public FacilityBooking(String memberName, int startHour, int hours) throws FacilityException {
        setMemberName(memberName);
        setStartHour(startHour);
        setHours(hours);
    }

    public abstract double calculateCost();

    public abstract String getType();

    public abstract String toCsvLine();

    // Turns one line of facilities.csv back into an object
    public static FacilityBooking fromCsvLine(String line) throws FacilityException {
        String[] parts = line.split(",");
        if (parts.length == 5 && parts[0].equals("COURT")) {
            return new CourtBooking(parts[1], Integer.parseInt(parts[2]),
                    Integer.parseInt(parts[3]), Integer.parseInt(parts[4]));
        }
        if (parts.length == 5 && parts[0].equals("POOL")) {
            return new PoolLaneBooking(parts[1], Integer.parseInt(parts[2]),
                    Integer.parseInt(parts[3]), Integer.parseInt(parts[4]));
        }
        if (parts.length == 4 && parts[0].equals("SAUNA")) {
            return new SaunaBooking(parts[1], Integer.parseInt(parts[2]),
                    Integer.parseInt(parts[3]));
        }
        throw new FacilityException("Unknown line: " + line);
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) throws FacilityException {
        if (memberName == null || memberName.trim().isEmpty()) {
            throw new FacilityException("Member name cannot be empty.");
        }
        if (memberName.contains(",")) {
            throw new FacilityException("Member name cannot contain a comma.");
        }
        this.memberName = memberName.trim();
    }

    public int getStartHour() {
        return startHour;
    }

    public void setStartHour(int startHour) throws FacilityException {
        if (startHour < 6 || startHour > 22) {
            throw new FacilityException("Start hour must be between 6 and 22.");
        }
        this.startHour = startHour;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) throws FacilityException {
        if (hours < 1 || hours > 4) {
            throw new FacilityException("Hours must be between 1 and 4.");
        }
        this.hours = hours;
    }

    // The two methods required by the Billable interface
    @Override
    public double getAmount() {
        return calculateCost();
    }

    @Override
    public String getBillTo() {
        return memberName;
    }
}
