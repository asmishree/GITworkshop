import java.util.*;
class BOXC {
    int length;
    int breadth;
    int height;

    int volume(int length, int breadth,int height) {
        return length * breadth * height;
    }
}
public class Demo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BOXC b = new BOXC();

        System.out.print("Enter length: ");
        b.length = sc.nextInt();

        System.out.print("Enter breadth: ");
        b.breadth = sc.nextInt();

        System.out.print("Enter height: ");
        b.height = sc.nextInt();

        int volume = b.volume(b.length, b.breadth, b.height);
        System.out.println("Volume: " + volume);

        sc.close();
    }
}
