// 2 number from user using scanner class and print their sum
import java.util.*;

class Scansum
{
  public static void main()
  {
	Scanner sc = new Scanner(System.in);

        System.out.println("Enter two integers");

        int num1 = sc.nextInt();

        int num2 = sc.nextInt();

        sc.close();

        System.out.println("The first number is: " + num1);
        System.out.println("The second number is: " + num2);

        int sum = num1 + num2;
        System.out.println("The sum of the two numbers is: " + sum);
    }
}