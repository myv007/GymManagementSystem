
package model.training;

/**
 * Represents a partner training package.
 *
 * @author Wisdom Chijioke (22410154)
 */
public class PartnerPackage extends TrainingPackage {

    private String partnerName;

    public PartnerPackage(String clientName, String trainerName,
                          int sessions, double pricePerSession,
                          String partnerName)
            throws TrainingException {

        super(clientName, trainerName, sessions, pricePerSession);
        setPartnerName(partnerName);
    }

    public String getPartnerName() {
        return partnerName;
    }

    public void setPartnerName(String partnerName)
            throws TrainingException {

        if (partnerName == null || partnerName.trim().isEmpty()) {
            throw new TrainingException(
                    "Partner name cannot be empty.");
        }

        String cleanedName = partnerName.trim();

        if (cleanedName.contains(",")) {
            throw new TrainingException(
                    "Partner name cannot contain a comma.");
        }

        if (cleanedName.equalsIgnoreCase(getClientName())) {
            throw new TrainingException(
                    "Partner must be a different person from the client.");
        }

        this.partnerName = cleanedName;
    }

    @Override
    public double calculatePrice() {
        return getSessions() * getPricePerSession() * 1.5;
    }

    @Override
    public String getType() {
        return "Partner";
    }

    @Override
    public String toCsvLine() {
        return "PARTNER," + getClientName() + ","
                + getTrainerName() + "," + getSessions()
                + "," + getPricePerSession() + ","
                + getPartnerName();
    }
}
