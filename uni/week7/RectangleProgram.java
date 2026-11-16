public class RectangleProgram {
    public static void main(String[] args) {
        Rectangle rectangle1 = new Rectangle(4, 5);
        Rectangle rectangle2 = new Rectangle(10, 2.5);
        Rectangle rectangle3 = new Rectangle(7, 7);

        System.out.println("Rectangle 1: perimeter = " + rectangle1.perimeter() + ", area = " + rectangle1.area());
        System.out.println("Rectangle 2: perimeter = " + rectangle2.perimeter() + ", area = " + rectangle2.area());
        System.out.println("Rectangle 3: perimeter = " + rectangle3.perimeter() + ", area = " + rectangle3.area());
    }
}