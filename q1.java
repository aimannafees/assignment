import java.util.Scanner;

public class q1 {

    public static void main(String[] args) {
        int om, mm;
        double p;
        Scanner x;
        x = new Scanner(System.in);

        System.out.println("Enter Obtained Marks: ");
        om = x.nextInt();

        System.out.println("Enter Maximum Marks: ");
        mm = x.nextInt();

        p = 1.0 * (om * 100) / mm;

        System.out.println("Percentage is: " + p);

    }
}
