import java.util.Scanner;
public class AreaOfParameter{
 public static void main(String args[]){
    Scanner scanner = new Scanner(System.in);
  System.out.println("Enter the length");
   double length = scanner.nextDouble();
   System.out.println("Enter the width:");
   double width = scanner.nextDouble();
double area=length * width;
double sperimeter = 2.0 *(length+width);
System.out.println("Area: %.2f square units%n" ,area);
System.out.println("perimeter: %.2f units%n" ,parameter);
scanner.close();

}
}