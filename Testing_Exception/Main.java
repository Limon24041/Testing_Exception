import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Enter Department (CSE/ICT/EEE/BBA/ME/CE): ");
        String dept = sc.nextLine();

        try {
            AgeValidator.validateAge(age);
            DeptValidator.validateDept(dept);

            System.out.println(" Valid Input! Age & Department Accepted.");

        } catch (InvalidAgeException e) {
            System.out.println("Age Error: " + e.getMessage());

        } catch (InvalidDeptException e) {
            System.out.println("Department Error: " + e.getMessage());
        }

        sc.close();
    }
}
