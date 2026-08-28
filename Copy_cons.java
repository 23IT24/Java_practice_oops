class Stud2{
    int rollno=0;
    int mark=0;
    
    Stud2(int r,int m){
        this.rollno=r;
        this.mark=m;
    }
    Stud2(Stud2 obj1){
        this.rollno=obj1.rollno;
        this.mark=obj1.mark;
    }
}

public class Copy_cons {
    public static void main(String [] args){

        Stud2 s1=new Stud2(24,90);
        Stud2 s2=new Stud2(s1);
        System.out.println(s2.rollno);
        System.out.println(s2.mark);
    }
}
