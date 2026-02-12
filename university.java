
import java.util.*;
public class university {
  public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    float gresc ,tofelsc,gre, tofel;
    System.out.println("enter GRE marks");
    gresc= sc.nextFloat();
    System.out.println("enter TOFEL marks");
    tofelsc= sc.nextFloat();
    if(gresc<0 || gresc>340 || tofelsc<0 || tofelsc>120)
    {
        System.out.println("Enter valid scores");
    }
    else
    {
    gre = (gresc*100)/340;
    tofel=(tofelsc*100)/120;
    sc.close();
    if (gre>=70 && tofel>=70)
    {
        System.out.println("University- Oxford\n Department-CS");
    }
    else if (gre >=70 &&  tofel>=60)
    {
         System.out.println("University- Oxford\n Department-EC");
    }
     else if (gre >=70 &&  tofel>=50)
    {
         System.out.println("University- Oxford\n Department-Electical");
    }
     else if (gre >=60 && gre <=70  &&  tofel>=50)
    {
         System.out.println("University- MIT \n Department-CSE");
    }
     else if (gre >=50 && gre <60  &&  tofel>=50)
    {
         System.out.println("University- MIT \n Department-Chemical");
    }
     else if (gre >=50  &&  tofel>=50)
    {
         System.out.println("University- MIT \n Department-Civil");
    }
  }
}
}
