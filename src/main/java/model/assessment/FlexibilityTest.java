package model.assessment;

// sit and reach test evaluation logic for the flexiblity

/** @author Mievee Uyu (22401288) */
public class FlexibilityTest extends Assessment {

    private double reachCm;

    public FlexibilityTest(String memberName, int age, double reachCm) throws AssessmentException{
        super(memberName, age);
        setReachCm(reachCm);
    }

    public double getReachCm(){
        return reachCm;
    }

    public void setReachCm(double reachCm) throws AssessmentException {
        if (reachCm < -30 || reachCm > 60){
            throw new AssessmentException("Reach distance must be between -30 and 60 cm.");
        }
        this.reachCm = reachCm;
    }
    // older ppl get lower target
    public double getTarget() {
        return 30 - getAge() / 5.0;
    }
    @Override
    public  int calculateScore(){
        return clamp(50 + 2.5 * (reachCm - getTarget()));
    }
    @Override
    public String getType() {
        return "Flexibility";
    }
    @Override
    public String toCsvLine() {
        return "FLEXIBILITY," + getMemberName() + "," + getAge() + "," + reachCm;
    }
}
