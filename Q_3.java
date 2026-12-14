import java.util.Scanner;
public class Q_3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        System.out.println("Enter first number: ");
        double b = sc.nextDouble();
        System.out.println("Enter second number: ");
        System.out.println("Enter operator(+, -, *, /)");
        char op = sc.next().charAt(0);
        switch (op){
            case '+':
                System.out.println("Result: " + (a + b));
            break;
            case '-':
                System.out.println("Result: " + (a - b));
            break;
            case '*':
                System.out.println("Result: " + (a * b));
            break;
            case '/':
                if(b != 0){
                    System.out.println("Result: " + (a / b));
                }
                else{
                    System.out.println("Cannot be divided by 0");
                }
            break;
            default:
                System.out.println("Invalid operator used.");
        }
        sc.close();
    }
}
