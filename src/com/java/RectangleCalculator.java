import java.util.Scanner;
public class RectangleCalculator{
 public static void main(String args[]){
    Scanner scanner = new Scanner(System.in);
  System.out.println("Enter the length");
   double length = scanner.nextDouble();
   System.out.println("Enter the width:");
   double width = scanner.nextDouble();
double area=length * width;
double perimeter = 2.0 *(length+width);
System.out.printf("Area: %.2f square units%n" ,area);
System.out.printf("perimeter: %.2f units%n" ,perimeter);
scanner.close();

}
}