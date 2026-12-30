
package model.training;

/**
 * Represents an online training package.
 *
 * @author Wisdom Chijioke (22410154)
 */
public class OnlinePackage extends TrainingPackage {

    private int checkInsPerWeek;

    public OnlinePackage(String clientName, String trainerName,
                         int sessions, double pricePerSession,
                         int checkInsPerWeek)
            throws TrainingException {

        super(clientName, trainerName, sessions, pricePerSession);
        setCheckInsPerWeek(checkInsPerWeek);
    }

    public int getCheckInsPerWeek() {
        return checkInsPerWeek;
    }

    public void setCheckInsPerWeek(int checkInsPerWeek)
            throws TrainingException {

        if (checkInsPerWeek < 0 || checkInsPerWeek > 7) {
            throw new TrainingException(
                    "Check-ins must be between 0 and 7 per week.");
        }

        this.checkInsPerWeek = checkInsPerWeek;
    }

    @Override
    public double calculatePrice() {
        return getSessions()
                * (0.6 * getPricePerSession()
                + 2 * checkInsPerWeek);
    }

    @Override
    public String getType() {
        return "Online";
    }

    @Override
    public String toCsvLine() {
        return "ONLINE," + getClientName() + ","
                + getTrainerName() + "," + getSessions()
                + "," + getPricePerSession() + ","
                + getCheckInsPerWeek();
    }
}
