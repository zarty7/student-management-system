public class GradeCalculator {

    public static String calculateGrade(double gpa) {
        if (gpa >= 3.7) return "A";
        if (gpa >= 3.3) return "A-";
        if (gpa >= 3.0) return "B+";
        if (gpa >= 2.7) return "B";
        if (gpa >= 2.3) return "B-";
        if (gpa >= 2.0) return "C+";
        return "D";
    }

    public static boolean isHonorStudent(double gpa) {
        return gpa >= 3.5;
    }

    public static double calculateAverageGPA(double[] gpas) {
        if (gpas == null || gpas.length == 0) return 0.0;
        double sum = 0;
        for (double gpa : gpas) sum += gpa;
        return sum / gpas.length;
    }
}
