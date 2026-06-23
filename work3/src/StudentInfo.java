import java.util.Scanner;

public class StudentInfo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // take input
        System.out.println("Enter Full Name: ");
        String fullName = input.nextLine();

        System.out.println("Enter Index Number: ");
        String indexNumber = input.nextLine();

        System.out.println("Enter age");
        int age = input.nextInt();

        System.out.println("Enter gender (m/f)");
        char gender = input.next().charAt(0);

        System.out.println("Enter Level");
        int level = input.nextInt();

        System.out.println("Enter Department:");
        input.nextLine();
        String department = input.nextLine();

        System.out.println("Enter GPA: ");
        double gpa = input.nextDouble();

        //Determine Adult or not
        boolean isAdult = age >=18;
        String adultStatus = isAdult ? "YES" : "NO";

        //GPA
        String academicClass;
        if (gpa >= 4.5 && gpa <= 5.0) {
            academicClass = "First Class";

        } else if (gpa >= 3.5 && gpa <= 4.49) {
            academicClass = "Second Class";
        } else if (gpa >= 2.5 && gpa <= 3.49) {
            academicClass = "Third Class";
        } else {
            academicClass = "pass";
        }

        // Student Profile format
        System.out.println("\n ===== STUDENT INFO ====");
        System.out.println("Full Name: " + fullName);
        System.out.println("Index Number: " + indexNumber);
        System.out.println("age: " + age);
        System.out.println("gender: " + gender);
        System.out.println("Level: " + level);
        System.out.println("Department: " + department);
        System.out.println("GPA: " + gpa);
        System.out.println("Adult Status:" + adultStatus);
        System.out.println("Academic Class:" + academicClass);


    }
}
