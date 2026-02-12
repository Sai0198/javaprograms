import java.util.Scanner;
public class SimpleInterestCalculator{
 public static void main(String args[]){
   Scanner scanner = new Scanner(System.in);
     System.out.println("Enter The principal");
       double principal = scanner.nextDouble();
System.out.println("Enter The rate(%)");
       double rate = scanner.nextDouble();
System.out.println("Enter The time(years)");
       double time = scanner.nextDouble();
double simpleInterest=principal*rate*time/100.0;
double totalAmount= principal +simpleInterest;
  System.out.println();
        System.out.printf("Principal: Rs. %.2f%n", principal);
        System.out.printf("Rate: %.2f%%%n", rate);
        System.out.printf("Time: %.1f years%n", time);
        System.out.printf("Simple Interest: Rs. %.2f%n", simpleInterest);
        System.out.printf("Total Amount: Rs. %.2f%n", totalAmount);
scanner.close();
}
}
