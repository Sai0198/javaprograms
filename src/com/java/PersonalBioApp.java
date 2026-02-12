import java.util.Scanner;

public class PersonalBioApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("        PERSONAL BIO APP");
        System.out.println("====================================");
        System.out.println();

        System.out.println("Please provide your information:");
        System.out.println();

        System.out.print("Enter your full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.print("Enter your city: ");
        String city = scanner.nextLine();

        System.out.print("Enter your highest qualification: ");
        String qualification = scanner.nextLine();

        System.out.print("Enter your current profession: ");
        String profession = scanner.nextLine();

        System.out.print("Enter your email address: ");
        String email = scanner.nextLine();

        System.out.print("Enter your phone number: ");
        String phone = scanner.nextLine();

        System.out.print("Enter your favorite hobby: ");
        String hobby = scanner.nextLine();

        System.out.println();
        System.out.println("====================================");
        System.out.println("           BIO PROFILE");
        System.out.println("====================================");
        System.out.println("Full Name      : " + fullName);
        System.out.println("Age            : " + age);
        System.out.println("City           : " + city);
        System.out.println("Qualification  : " + qualification);
        System.out.println("Profession     : " + profession);
        System.out.println("Email          : " + email);
        System.out.println("Phone          : " + phone);
        System.out.println("Hobby          : " + hobby);
        System.out.println("====================================");

        System.out.println();
        System.out.println("Thank you for using Personal Bio App!");

        scanner.close();
    }
}
