import java.util.Scanner;
public class TemperatureConverter{
 public static void main(String args[]){
   Scanner scanner = new Scanner(System.in);
     System.out.println("Enter The Celsius");
       double Celsius = scanner.nextDouble();
      double Fahrenheit= (Celsius *9.0/5.0)+32.0;
System.out.printf("%.2f c= %.2f f%n",Celsius,Fahrenheit);
scanner.close();

}
}