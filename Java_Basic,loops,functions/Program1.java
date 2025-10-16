  import java.util.Scanner;
 public class Program1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number :");
        int num1 = sc.nextInt();

        System.out.println("Enter secound number : ");
        int num2 = sc.nextInt();

        int sum = num1 + num2;
        System.out.println("The sum of two number is : " + sum);
    }
    
}
