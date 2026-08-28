public class Constructor_ex {
    public static void  main(String[] args){
        Student s1=new Student(24,12345);
        Student s2=new Student(54,12345);
        s1.display();
        s2.display();
    }
}

class Student{
    int rollno=0;
    int mobile=0;
    Student(int r,int m){
         this.rollno=r;
         this.mobile=m;
    }
    void display(){
        System.out.println("rollno:"+rollno);
        System.out.println("mobile"+mobile);

    }
}
