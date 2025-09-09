public class Main {

    public static char gradeCalculator(int[] grades) {
        int sum = 0;

        for (int grade : grades) {
            sum += grade;
        }

        float average = (float) sum / grades.length; 
           
        if(average >= 90) {
            return 'A';
        } else if(average >= 80) {
            return 'B';
        } else if(average >= 70) {
            return 'C';
        } else if(average >= 60) {
            return 'D';
        } else {
            return 'F';
        }
        
    }

    public static void main(String[] args) {
        System.out.println("Welcome to the Grade Calculator!");

        int[] grades = {85, 90, 98, 92, 88};

        System.out.println("Your grade is: " + gradeCalculator(grades));
    }
}
