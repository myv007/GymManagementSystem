
package model.training;

import interfaces.Billable;

/**
 * Represents a training package.
 *
 * @author Wisdom Chijioke (22410154)
 */
public abstract class TrainingPackage implements Billable {

    private String clientName;
    private String trainerName;
    private int sessions;
    private double pricePerSession;

    public TrainingPackage(String clientName, String trainerName,
                           int sessions, double pricePerSession)
            throws TrainingException {

        setClientName(clientName);
        setTrainerName(trainerName);
        setSessions(sessions);
        setPricePerSession(pricePerSession);
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName)
            throws TrainingException {
        this.clientName = validateName(clientName, "Client name");
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName)
            throws TrainingException {
        this.trainerName = validateName(trainerName, "Trainer name");
    }

    public int getSessions() {
        return sessions;
    }

    public void setSessions(int sessions)
            throws TrainingException {
        if (sessions < 1 || sessions > 50) {
            throw new TrainingException(
                    "Sessions must be between 1 and 50.");
        }
        this.sessions = sessions;
    }

    public double getPricePerSession() {
        return pricePerSession;
    }

    public void setPricePerSession(double pricePerSession)
            throws TrainingException {
        if (!Double.isFinite(pricePerSession)
                || pricePerSession <= 0
                || pricePerSession > 200) {
            throw new TrainingException(
                    "Price per session must be more than 0 and at most 200.");
        }
        this.pricePerSession = pricePerSession;
    }

    private String validateName(String name, String field)
            throws TrainingException {
        if (name == null || name.trim().isEmpty()) {
            throw new TrainingException(field + " cannot be empty.");
        }

        String cleanedName = name.trim();

        if (cleanedName.contains(",")) {
            throw new TrainingException(
                    field + " cannot contain a comma.");
        }

        return cleanedName;
    }

    public abstract double calculatePrice();

    public abstract String getType();

    public abstract String toCsvLine();

    @Override
    public double getAmount() {
        return calculatePrice();
    }

    @Override
    public String getBillTo() {
        return clientName;
    }

    public static TrainingPackage fromCsvLine(String line)
            throws TrainingException {

        String[] parts = line.split(",", -1);

        try {
            if (parts.length == 5 && parts[0].equals("ONEONONE")) {
                return new OneOnOnePackage(
                        parts[1], parts[2],
                        Integer.parseInt(parts[3]),
                        Double.parseDouble(parts[4]));
            }

            if (parts.length == 6 && parts[0].equals("PARTNER")) {
                return new PartnerPackage(
                        parts[1], parts[2],
                        Integer.parseInt(parts[3]),
                        Double.parseDouble(parts[4]),
                        parts[5]);
            }

            if (parts.length == 6 && parts[0].equals("ONLINE")) {
                return new OnlinePackage(
                        parts[1], parts[2],
                        Integer.parseInt(parts[3]),
                        Double.parseDouble(parts[4]),
                        Integer.parseInt(parts[5]));
            }
        } catch (TrainingException e) {
            throw e;
        }

        throw new TrainingException("Unknown line: " + line);
    }
}
