import java.util.Scanner;

public class AgeVoting {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int size = 10;
        int[] ages = new int[size];
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = input.nextInt();

            if (ages[i] < 0) {
                System.err.println("Invalid age.");
                System.exit(0);
            }
        }
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] >= 18) {
                System.out.println("Age " + ages[i] + " can vote");
            } else {
                System.out.println("Age " + ages[i] + " cannot vote");
            }
        }

        input.close();
    }
}