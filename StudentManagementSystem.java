import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    double marks;

    Student(int rollNo, String name, double marks){
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }
}

class StudentManagement {
    ArrayList<Student> students = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    void addStudent() {
        System.out.print("Enter roll number: ");
        int roll = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();
        students.add(new Student(roll, name, marks));
        System.out.println("Student added successfully!");
    }

    void displayStudents() {
        System.out.println("Student List:");
        for(Student s : students){
            System.out.println("Roll: " + s.rollNo + ", Name: " + s.name + ", Marks: " + s.marks);
        }
    }

    void searchStudent() {
        System.out.print("Enter roll number to search: ");
        int roll = sc.nextInt();
        for(Student s : students){
            if(s.rollNo == roll){
                System.out.println("Found: " + s.name + " with marks " + s.marks);
                return;
            }
        }
        System.out.println("Student not found");
    }

    void updateMarks() {
        System.out.print("Enter roll number to update marks: ");
        int roll = sc.nextInt();
        for(Student s : students){
            if(s.rollNo == roll){
                System.out.print("Enter new marks: ");
                s.marks = sc.nextDouble();
                System.out.println("Marks updated!");
                return;
            }
        }
        System.out.println("Student not found");
    }

    void deleteStudent() {
        System.out.print("Enter roll number to delete: ");
        int roll = sc.nextInt();
        if(students.removeIf(s -> s.rollNo == roll)){
            System.out.println("Student deleted!");
        } else {
            System.out.println("Student not found");
        }
    }

    void menu() {
        int choice;
        while(true){
            System.out.println("\n1.Add Student 2.Display Students 3.Search Student 4.Update Marks 5.Delete Student 6.Exit");
            choice = sc.nextInt();
            switch(choice){
                case 1: addStudent(); break;
                case 2: displayStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateMarks(); break;
                case 5: deleteStudent(); break;
                case 6: return;
                default: System.out.println("Invalid choice");
            }
        }
    }
}

public class StudentManagementSystem {
    public static void main(String[] args){
        StudentManagement sm = new StudentManagement();
        sm.menu();
    }
}
