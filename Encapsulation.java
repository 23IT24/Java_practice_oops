public class Encapsulation{
    public static void main(String[] args){
          Enc_app s1 =new Enc_app();
          s1.setRollno(24);
          System.out.println(s1.getRollno());
          s1.setMarks(541);
          System.out.println(s1.getMarks());
          s1.setCutoff(168);
          System.out.println(s1.getCutoff());
          

    }
}

class Enc_app{
    private int rollno=0;
    private int marks=0;
    private int cutoff=0;
    public void setRollno(int a){
        this.rollno=a;
    }
    public int getRollno(){
        return this.rollno;
    }
    public void setMarks(int b){
        this.marks=b;
    }
    public int getMarks(){
        return this.marks;
    }
    public void setCutoff(int c){
        this.cutoff=c;
    }
    public int getCutoff(){
        return this.cutoff;
    }

    }

    
        
    

    
