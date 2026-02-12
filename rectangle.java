
class rectangle {
    float length;
    float breadth;
     void area(){
        System.out.println("The area of rectangle is "+ (length*breadth));
     }
public static void main()
{
    rectangle obj = new rectangle();
    obj.length=5;
    obj.breadth=4;
    obj.area();
}
}