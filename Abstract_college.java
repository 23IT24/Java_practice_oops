abstract class college{
    abstract void clgname();
    int classes=50;
    int floors=5;
    int teachers=50;
}

class dept extends college{
    void clgname(){
        System.out.println("kgisl");
    }
    String deptname="IT";
    int teachers=10;
}

class student extends dept{
    int rollno=12345;
    int classno=612;
}

public class Abstract_college {
    public static void main(String[]args){
        dept d1=new dept();
        student s1=new student();

        d1.clgname();
        System.out.println(d1.floors);
        s1.clgname();
        System.out.println(s1.teachers);
        System.out.println(s1.classes);
    }
}
