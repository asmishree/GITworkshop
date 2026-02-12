//repeat same ques with switch class

import java.util.*;
public class universitysc {
    public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    float gresc ,toeflsc,gre, toefl;
    int greLevel;
    System.out.println("enter GRE marks");
    gresc= sc.nextFloat();
    System.out.println("enter TOFEL marks");
    toeflsc= sc.nextFloat();
    if(gresc<0 || gresc>340 || toeflsc<0 || toeflsc>120)
    {
        System.out.println("Enter valid scores");
    }
    else
    {
    gre = (gresc*100)/340;
    toefl=(toeflsc*100)/120;
    
    sc.close();
        if (gre >= 70)
            greLevel = 3;
        else if (gre >= 59)
            greLevel = 2;
        else if (gre >= 50)
            greLevel = 1;
        else
            greLevel = 0;

        switch (greLevel) {

            case 3:   // GRE >= 70
                if (toefl >= 70) {
                    System.out.println("University: Oxford");
                    System.out.println("Department: Computer Science");
                }
                else if (toefl >= 60) {
                    System.out.println("University: Oxford");
                    System.out.println("Department: Electronics");
                }
                else if (toefl >= 50) {
                    System.out.println("University: Oxford");
                    System.out.println("Department: Electrical");
                }
                else {
                    System.out.println("Not eligible");
                }
                break;

            case 2:   // GRE 59–69
                if (toefl >= 50) {
                    System.out.println("University: MIT");
                    System.out.println("Department: Chemical");
                }
                else {
                    System.out.println("Not eligible");
                }
                break;

            case 1:   // GRE 50–58
                if (toefl >= 50) {
                    System.out.println("University: MIT");
                    System.out.println("Department: Civil");
                }
                else {
                    System.out.println("Not eligible");
                }
                break;

            default:
                System.out.println("Sorry! You are not eligible for any university.");
        }

        sc.close();
    }
}
}
