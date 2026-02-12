import java.util.*;
class great {
    public static void main()
    {
     int a, b;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the first number");
    a= sc.nextInt();
    System.out.println("Enter the second number");
    b= sc.nextInt();
    if(a>b)
       System.out.println("First number is greater");
        else
        System.out.println("second number is greater");
    sc.close();
}
}

