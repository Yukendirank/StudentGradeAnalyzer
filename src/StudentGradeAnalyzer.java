import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeAnalyzer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> marks = new ArrayList<>();

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        // Input marks for each subject
        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            int mark = sc.nextInt();
            marks.add(mark);
        }

        // Processing
        int total = 0;
        int highest = marks.get(0);
        int lowest = marks.get(0);

        for (int m : marks) {
            total += m;
            if (m > highest) highest = m;
            if (m < lowest) lowest = m;
        }

        double average = (double) total / marks.size();

        // Display results
        System.out.println("\n===== SINGLE STUDENT GRADE REPORT =====");
        System.out.println("Marks: " + marks);
        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + average);
        System.out.println("Highest Mark: " + highest);
        System.out.println("Lowest Mark: " + lowest);

        // Grade category
        System.out.print("Overall Grade: ");
        if (average >= 90)
            System.out.println("A+");
        else if (average >= 75)
            System.out.println("A");
        else if (average >= 60)
            System.out.println("B");
        else if (average >= 40)
            System.out.println("C");
        else
            System.out.println("F");

        sc.close();
    }
}
