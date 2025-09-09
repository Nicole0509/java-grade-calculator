public class Main {

    public static float gradeCalculator(int[] grades) {
        int sum = 0;

        for (int grade : grades) {
            sum += grade;
        }

        return (float) sum / grades.length; // cast to float to avoid truncation
    }

    public static void main(String[] args) {
        System.out.println("Welcome to the Grade Calculator!");

        int[] grades = {85, 90, 78, 92, 88};

        float average = gradeCalculator(grades);
        System.out.println("The average grade is: " + average);
    }
}
