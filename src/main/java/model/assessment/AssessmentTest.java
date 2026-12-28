package model.assessment;

import java.util.ArrayList;
import java.util.List;

public class AssessmentTest {

    public static void main(String[] args) {
        try {
            List<Assessment> list = new ArrayList<>();
            list.add(Assessment.fromCsvLine("BMI,Lina Saleh,25,70.0,1.75"));
            list.add(Assessment.fromCsvLine("ENDURANCE,Kai Demir,30,5.0,30.0"));
            list.add(Assessment.fromCsvLine("FLEXIBILITY,Mona Ali,20,30.0"));

            int total = 0;
            for (Assessment a : list) {              // R3: one loop, three different rules
                System.out.println(a.getType() + " | " + a.getMemberName()
                        + " | score " + a.calculateScore() + " | " + a.getLevel());
                total += a.calculateScore();
            }
            System.out.println("Average fitness score: " + (double) total / list.size());

            new BmiAssessment("Test", 10, 70, 1.75);   // age 10 is wrong on purpose
        } catch (AssessmentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}