package model.assessment;

//recoreds how a member by how fast they run in kilometer per mintue

/** @author Mievee Uyu (22401288) */
public class EnduranceTest extends Assessment {

    private double distanceKm;
    private double mintues;
    
    public EnduranceTest(String memberName, int age, double distanceKm, double mintues) throws AssessmentException {
        super( memberName, age);
        setDistanceKm(distanceKm);
        setMintues(mintues);
    }
    public double getDistanceKm(){
        return distanceKm;
    }

    public void setDistanceKm(double distanceKm) throws AssessmentException {
        if (distanceKm < 0.5 || distanceKm > 42.2) {
            throw new AssessmentException("Distance must be between 0.5 and 42.2 km.");
        }
        this.distanceKm = distanceKm;
    }
    public double getMintues(){
        return mintues;
    }
    public void setMintues(double mintues) throws AssessmentException {
        if (mintues < 1 || mintues > 300 ) {
            throw new AssessmentException("Time must be between 1 and 300 minutes.");
        }
        this.mintues = mintues;
    }

    public double getPace() {
        return mintues / distanceKm;
    }

    @Override
    public int calculateScore() {
        return clamp(140 - 10 * getPace());
    }
    @Override
    public String getType() {
        return "Endurance";
    }
    @Override
    public  String toCsvLine() {
        return "ENDURANCE," + getMemberName() + "," + getAge() + "," + distanceKm + "," + mintues;
    }
}
