package GradeNested;

public class GradeNested {
    public String getGradeInfo(String subject, int score) {
        String grade;

        if (subject.equals("Math")) {
            // Grading rules untuk Math
            if (score >= 90) {
                grade = "A";
            } else if (score >= 75) {
                grade = "B";
            } else if (score >= 60) {
                grade = "C";
            } else {
                grade = "F";
            }
            return "Subject: Math, Grade: " + grade;

        } else if (subject.equals("English")) {
            // Grading rules untuk English
            if (score >= 85) {
                grade = "A";
            } else if (score >= 70) {
                grade = "B";
            } else if (score >= 55) {
                grade = "C";
            } else {
                grade = "F";
            }
            return "Subject: English, Grade: " + grade;

        } else {
            // Jika subject bukan Math atau English
            return "Subject: Unknown, Grade: N/A";
        }
    }
}
