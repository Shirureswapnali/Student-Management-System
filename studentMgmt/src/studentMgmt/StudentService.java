package studentMgmt;
import java.util.*;
public class StudentService {

    ArrayList<Student> students = new ArrayList<>();


    void addStudent() {

        Scanner sc = new Scanner(System.in);

        Student s1 = new Student();

        System.out.print("Enter Student ID: ");
        s1.id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        s1.name = sc.nextLine();

        System.out.print("Enter Student Age: ");
        s1.age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Gender: ");
        s1.gender = sc.nextLine();

        System.out.print("Enter Student Course: ");
        s1.course = sc.nextLine();

        System.out.print("Enter Student Email: ");
        s1.email = sc.nextLine();

        System.out.print("Enter Student Phone Number: ");
        s1.phonenumber = sc.nextLong();

        System.out.print("Enter Student Marks: ");
        s1.marks = sc.nextDouble();


        students.add(s1);

        System.out.println("Student Added Successfully");
    }


    void viewAllStudents() {

        if(students.isEmpty()) {

            System.out.println("No Student Records Found");
            return;
        }


        for(Student s : students) {

            System.out.println("-----------------------");

            System.out.println("ID : " + s.id);
            System.out.println("Name : " + s.name);
            System.out.println("Age : " + s.age);
            System.out.println("Gender : " + s.gender);
            System.out.println("Course : " + s.course);
            System.out.println("Email : " + s.email);
            System.out.println("Phone : " + s.phonenumber);
            System.out.println("Marks : " + s.marks);
        }
    }


    void searchStudent() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Student ID to search");

        int searchId = sc.nextInt();


        boolean found = false;


        for(Student s : students) {

            if(s.id == searchId) {

                System.out.println("Student Found");

                System.out.println(
                    s.id+" "+
                    s.name+" "+
                    s.age+" "+
                    s.gender+" "+
                    s.course+" "+
                    s.email+" "+
                    s.phonenumber+" "+
                    s.marks
                );

                found = true;
                break;
            }
        }


        if(!found) {

            System.out.println("Student Not Found");
        }
    }


    void updateStudent() {

        Scanner sc = new Scanner(System.in);


        System.out.println("Enter Student ID to update");

        int updateId = sc.nextInt();
        sc.nextLine();


        boolean found = false;


        for(Student s : students) {


            if(s.id == updateId) {


                System.out.println("Enter New Name");
                s.name = sc.nextLine();


                System.out.println("Enter New Age");
                s.age = sc.nextInt();
                sc.nextLine();


                System.out.println("Enter New Gender");
                s.gender = sc.nextLine();


                System.out.println("Enter New Course");
                s.course = sc.nextLine();


                System.out.println("Enter New Email");
                s.email = sc.nextLine();


                System.out.println("Enter New Phone Number");
                s.phonenumber = sc.nextLong();


                System.out.println("Enter New Marks");
                s.marks = sc.nextDouble();


                System.out.println("Student Updated Successfully");

                found = true;

                break;
            }
        }


        if(!found) {

            System.out.println("Student ID Not Found");
        }
    }



    void deleteStudent() {

        Scanner sc = new Scanner(System.in);


        System.out.println("Enter Student ID to delete");

        int deleteId = sc.nextInt();


        boolean found = false;


        for(int i=0; i<students.size(); i++) {


            if(students.get(i).id == deleteId) {


                students.remove(i);


                System.out.println("Student Deleted Successfully");


                found = true;

                break;
            }
        }


        if(!found) {

            System.out.println("Student Not Found");
        }
    }
}
