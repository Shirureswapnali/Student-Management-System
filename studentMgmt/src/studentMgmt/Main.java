package studentMgmt;
import java.util.Scanner;
public class Main {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        StudentService s1 = new StudentService();

        int ch;

        do {

            System.out.println("Student management project");
            System.out.println("1.Add Student");
            System.out.println("2.View all Student");
            System.out.println("3.Search Student");
            System.out.println("4.Update Student");
            System.out.println("5.Delete Student");
            System.out.println("6.Exit Student");

            System.out.println("Enter your choice");

            ch = sc.nextInt();

            switch(ch) {

            case 1:
                s1.addStudent();
                break;

            case 2:
                s1.viewAllStudents();
                break;

            case 3:
                s1.searchStudent();
                break;

            case 4:
                s1.updateStudent();
                break;

            case 5:
                s1.deleteStudent();
                break;

            case 6:
                System.out.println("Thank you for executing code");
                break;

            default:
                System.out.println("Enter valid choice");
            }

        } while(ch != 6);

        sc.close();
    }
}