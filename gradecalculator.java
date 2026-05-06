import java.util.Scanner;

public class gradecalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of subjects: ");
        int numSubjects = sc.nextInt();

        int totalMark = 0;

        for (int i = 1; i <= numSubjects; i++) {
            int marks;

            while (true) {
                System.out.println("Enter the mark of subject " + i + " (0-100): ");
                marks = sc.nextInt();

                if (marks >= 0 && marks <= 100) {
                    break;
                } else {
                    System.out.println("Invalid mark, please enter between 0 and 100.");
                }
            }

            totalMark += marks;
        }

        System.out.println("Student Result:");
        System.out.println("Total marks obtained: " + totalMark);

        int avgPerc = totalMark / numSubjects;
        System.out.println("Average percentage: " + avgPerc);

        if (avgPerc >= 90) {
            System.out.println("A*");
        } else if (avgPerc >= 80) {
            System.out.println("A");
        } else if (avgPerc >= 70) {
            System.out.println("B*");
        } else if (avgPerc >= 60) {
            System.out.println("B");
        } else if (avgPerc >= 50) {
            System.out.println("C*");
        } else if (avgPerc >= 40) {
            System.out.println("C");
        } else {
            System.out.println("Fail");
        }

        sc.close();
    }
}
