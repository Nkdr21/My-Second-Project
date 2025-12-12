import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Calculate area of a rectangle

        double width = 0.0;
        double height = 0.0;
        double area = 0.0;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter width: ");
        width = input.nextDouble();

        System.out.print("Enter height: ");
        height = input.nextDouble();

        area =  width * height;

        System.out.println("Area is: " + area);
        input.close();
    }
}
