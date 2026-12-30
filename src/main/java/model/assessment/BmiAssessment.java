package model.assessment;

/** @author Mievee Uyu (22401288) */
public class BmiAssessment extends Assessment {

    private double weightKg;
    private double heightM;

    public BmiAssessment(String memberName, int age, double weightKg, double heightM) throws AssessmentException {

        super(memberName, age);
        setWeightKg(weightKg);
        setHeightM(heightM);
    }

    public double getWeightKg() {
        return weightKg;
    }
    public double getHeightM() {
        return heightM;
    }

    public void setWeightKg(double weightKg) throws AssessmentException {

        if (weightKg < 30 || weightKg > 250) {
            throw new AssessmentException("Weight is outside the acceptable range 30–250 kg. Please seek medical assessment before proceeding.");
        }
         this.weightKg = weightKg;
    }

    public void setHeightM(double heightM) throws AssessmentException { 
        if (heightM < 0.5 || heightM > 2.5) {
            throw new AssessmentException("Weight is outside the acceptable range 0.5 – 2.5 M. Please seek medical assessment before proceeding.");
        }
        this.heightM = heightM;
    }

    public double getBmi() {
        return weightKg / (heightM * heightM );
    }

    @Override
    public int calculateScore(){
        double bmi = getBmi();
        if ( bmi < 18.5) {
            return clamp(100 -(18.5 - bmi) * 10);
        } else if ( bmi > 24.9) {
            return clamp(100 - (bmi - 24.9) * 10);
        } else {
            return 100;
        }
    }

    @Override
    public String getType() {
        return "BMI";
    }

    @Override
    public String toCsvLine() {
        return "BMI," + getMemberName() + "," + getAge() + "," + weightKg + "," + heightM;
    }
}
