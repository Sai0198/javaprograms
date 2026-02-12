import java.util.Scanner;
public class VoteEligibleAge{
public static void main(String [] args){
Scanner scanner = new Scanner(System.in);
System.out.println("Enter the age");
  if(scanner.hasNextInt()){
int age=scanner.nextInt();
System.out.println("Eligible to vote");
}else{
 System.out.println("not eligible to vote");
}
}
}
