public class TestShape {
    public static void main(String[] args) {
        Shape s1 = new Rectangle("Red", 4, 5);
        System.out.println(s1);
        System.out.println("Dien tich Rectangle: " + s1.getArea());

        Shape s2 = new Triangle("Blue", 4, 5);
        System.out.println(s2);
        System.out.println("Dien tich Triangle: " + s2.getArea());
    }
}