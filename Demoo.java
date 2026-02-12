import java.util.*;

class Box {
    double length;
    double breadth;
    double height;

    double volume() {
        return length * breadth * height;
    }
}

public class Demoo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Box b = new Box();

        System.out.print("Enter length: ");
        b.length = sc.nextDouble();

        System.out.print("Enter breadth: ");
        b.breadth = sc.nextDouble();

        System.out.print("Enter height: ");
        b.height = sc.nextDouble();

        double volume = b.volume();
        System.out.println("Volume: " + volume);

        sc.close();
    }
}
