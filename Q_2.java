import java.util.Scanner;
public class Q_2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println("Enter a number: ");                           
        if(num % 2 == 0){
            System.out.println("Even Nummber");
        }
        else{
            System.out.println("Odd Number");
        }
        sc.close();
    }
}
