package model.assessment;


// this class is for a fitness test done by gym member. every test have different score

/** @author Mievee Uyu (22401288) */
public abstract class Assessment {

    private String memberName;
    private int age;

    public Assessment(String memberName, int age) throws AssessmentException {
        setMemberName(memberName);
        setAge(age);
    }

    public String getMemberName() {
        return memberName;
    }

    public int getAge() {
         return age;
    }

    public void setMemberName(String memberName) throws AssessmentException {
        if (memberName == null || memberName.trim().isEmpty()) {
            throw new AssessmentException("Member name cannot be empty.");
        } if (memberName.matches(".*\\p{P}.*")){
            throw new AssessmentException("Member name cannot conation a punctuation.");
        } 
        this.memberName = memberName.trim();

    }

    public void setAge(int age) throws AssessmentException {
        if (age < 12 || age > 90 ) {
            throw new AssessmentException("Age must be between 12 and 90.");
        }
        this.age = age;
    }
    
    public abstract int calculateScore();
    public abstract String getType();
    public abstract String toCsvLine();

    public String getLevel() {
        int score = calculateScore();
        if (score >= 80) {
            return "Excellent";
        } else if (score >= 60) {
            return "Good";
        } else if (score >= 40) {
            return "Fair";
        } else {
            return "Needs work";
        }
    }

    protected static int clamp(double score) {
        if (score < 0) {
            score = 0;
        }
        if (score > 100) {
            score = 100;
        }
        return (int) Math.round(score);
    }
    public static Assessment fromCsvLine(String line) throws AssessmentException {
        String[] parts = line.split(",");
        String type = parts[0];
        String name = parts[1];
        int age = Integer.parseInt(parts[2]);
        if (type.equals("BMI") && parts.length == 5) {
            return new BmiAssessment(name, age, Double.parseDouble(parts[3]), Double.parseDouble(parts[4]));
        } else if (type.equals("ENDURANCE") && parts.length == 5) {
            return new EnduranceTest(name, age, Double.parseDouble(parts[3]), Double.parseDouble(parts[4]));
        } else if (type.equals("FLEXIBILITY") && parts.length == 4) {
            return new FlexibilityTest(name, age, Double.parseDouble(parts[3]));
        } else {
            throw new AssessmentException("Unknown assessment line: " + line);
        }
    }
}
