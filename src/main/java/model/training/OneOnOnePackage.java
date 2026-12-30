
package model.training;

/**
 * Represents a one-on-one training package.
 *
 * @author Wisdom Chijioke (22410154)
 */
public class OneOnOnePackage extends TrainingPackage {

    public OneOnOnePackage(String clientName, String trainerName,
                           int sessions, double pricePerSession)
            throws TrainingException {
        super(clientName, trainerName, sessions, pricePerSession);
    }

    @Override
    public double calculatePrice() {
        double total = getSessions() * getPricePerSession();

        if (getSessions() >= 10) {
            total = total * 0.90;
        }

        return total;
    }

    @Override
    public String getType() {
        return "One-on-one";
    }

    @Override
    public String toCsvLine() {
        return "ONEONONE," + getClientName() + ","
                + getTrainerName() + "," + getSessions()
                + "," + getPricePerSession();
    }
}
