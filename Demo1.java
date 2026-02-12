// Box class
class Box {

    int l, b, h;
   Box(int length, int breadth, int height) {
        l = length;
        b = breadth;
        h = height;
    }
    int volume() {
        return l * b * h;
    }
}

// Demo class
public class Demo1 {

    public static void main(String[] args) {

        Box box1 = new Box(3, 4, 5);
        Box box2 = new Box(6, 7, 8);

        System.out.println("Volume of Box 1 = " + box1.volume());
        System.out.println("Volume of Box 2 = " + box2.volume());
    }
}
