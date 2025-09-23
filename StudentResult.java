import java.util.Scanner;
public class StudentResult {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Student Result Calculator");
        System.out.print("Enter number of subjects: ");
        int subjectsCount = scanner.nextInt();
        int[] marks = new int[subjectsCount];
        int totalMarks = 0;
        for (int i = 0; i < subjectsCount; i++) {
            while (true) {
                System.out.print("Enter marks for Subject " + (i + 1) + " (0–100): ");
                int mark = scanner.nextInt();
                if (mark >= 0 && mark <= 100) {
                    marks[i] = mark;
                    totalMarks += mark;
                    break; 
                } else {
                    System.out.println("Invalid input! Marks must be between 0 and 100. Try again.");
                }
            }
        }
        double average = (double) totalMarks / subjectsCount;
        char grade;
        if (average >= 90) {
            grade = 'A';
        } else if (average >= 75) {
            grade = 'B';
        } else if (average >= 50) {
            grade = 'C';
        } else if (average >= 35) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        System.out.println("\nStudent Results");
        System.out.println("Total Marks: " + totalMarks + " / " + (subjectsCount * 100));
        System.out.printf("Average Percentage: %.2f%%\n", average);
        System.out.println("Final Grade: " + grade);
        switch (grade) {
            case 'A' -> System.out.println("Excellent performance! Keep it up!");
            case 'B' -> System.out.println("Good job! You can aim higher!");
            case 'C' -> System.out.println("Fair effort. Work a little harder!");
            case 'D' -> System.out.println("You passed, but improvement is needed!");
            case 'F' -> System.out.println("Failed. Don’t give up, try again!");
        }
        scanner.close();
    }
}
