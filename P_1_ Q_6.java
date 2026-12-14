import java.util.Scanner;

public class P_1_Q_6 {
    public static void main(String[] args){
        String name, rollNo;
        double marks_1, marks_2, marks_3, total, percentage;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Name: ");
        name = sc.nextLine();
        System.out.println("Enter Roll number: ");
        rollNo = sc.next();
        System.out.println("Enter marks for English: ");
        marks_1 = sc.nextDouble();
        System.out.println("Enter marks for Maths: ");
        marks_2 = sc.nextDouble();
        System.out.println("Enter marks for History: ");
        marks_3 = sc.nextDouble();
        total = marks_1 + marks_2 + marks_3;
        final int T_MARKS = 300;
        percentage = total / T_MARKS * 100;
        System.out.println("Percentage: " + percentage);
    }
}
