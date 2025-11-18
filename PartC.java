import java.util.Scanner;

public class PartC {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

       
        System.out.print("Enter student name: ");
        String name = in.nextLine();

        // LOGIC ERROR #1:
        // min and max start with incorrect values. These prevent correct tracking of minimum and maximum scores.
        // int min = 0;
        // int max = -1;
        int min = 100;
        int max = 0;

        int total = 0;
        final int COUNT = 4;

        for (int i = 1; i <= COUNT; i++) {
            System.out.print("Enter score " + i + " (0-100): ");
            int s = in.nextInt();

            // LOGIC ERROR #2:
            // This condition is impossible because a number cannot be <0 AND >100.
            // if (s < 0 && s > 100) {
            if (s < 0 || s > 100) {
                if (s < 0)
                    s = 0;
                if (s > 100)
                    s = 100;
            }
            if (s < min)
                min = s;
            if (s > max)
                max = s;
            total += s;
        }

        // LOGIC ERROR #3:
        // Integer division occurs before casting, causing decimal loss.
        // double avg = (double) (total / COUNT);
        double avg = (double) total / COUNT;

        // Did the student pass?
        boolean passed = false;

        // LOGIC ERROR #4:
        // The stray semicolon ends the if prematurely,
        // making the block ALWAYS run.
        // if (avg >= 60)
        //     ;
        // {
        //     passed = true;
        // }
        if (avg >= 60)
            passed = true;

        char letter = 'F';
        if (avg >= 90) {
            letter = 'A';
        } else if (avg >= 80) {
            letter = 'B';
        } else if (avg >= 70) {
            letter = 'C';
        } else if (avg >= 60) {
            letter = 'D';
        } else {
            letter = 'F';
        }
        System.out.println("\n----- Report -----");
        System.out.println("Name: " + name);
        System.out.println("Highest single score recorded: " + max);
        System.out.println("Lowest single score recorded: " + min);
        System.out.println("Passed? " + passed);
        System.out.printf("Average: %.2f\n", avg);
        System.out.println("Letter grade: " + letter);

        in.close();
    }
}
       
        
        
      