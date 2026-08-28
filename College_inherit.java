import java.util.Scanner;

class Colleges {
    int classrooms = 40;
    int labs = 10;
    int teachers = 80;
    int floors = 4;
    int departments = 6;

    void collegeDetails() {
        System.out.println("College Details:");
        System.out.println("Classrooms: " + classrooms);
        System.out.println("Labs: " + labs);
        System.out.println("Teachers: " + teachers);
        System.out.println("Floors: " + floors);
        System.out.println("Departments: " + departments);
    }
}

class IT extends Colleges {
    int itTeachers = 12;
    int itStudents = 120;;
    int itClasses = 4;

    void itDetails() {
        System.out.println("\nIT Department Details:");
        System.out.println("IT Teachers: " + itTeachers);
        System.out.println("IT Students: " + itStudents);
        System.out.println("IT Classes: " + itClasses);
    }
}

class Student extends IT {
    void getRollNumber(String name) {
        if (name.equals("Sudarsini"))
            System.out.println("Roll Number: IT101");
        else if (name.equals("Anu"))
            System.out.println("Roll Number: IT102");
        else if (name.equals("Priya"))
            System.out.println("Roll Number: IT103");
        else
            System.out.println("Name not found");
    }
}

public class College_inherit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        s.collegeDetails();
        s.itDetails();

        System.out.print("\nEnter Student Name: ");
        String name = sc.nextLine();

        s.getRollNumber(name);

        sc.close();
    }
}