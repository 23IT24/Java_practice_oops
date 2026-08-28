import java.util.Scanner;
public class Vehicle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Apply a1 = new Apply();
        System.out.println("Enter the model");
        a1.model = sc.nextLine();  
        System.out.println("Enter the colour");   
        a1.colour = sc.nextLine();
        System.out.println("Enter true if you have Two Wheeler");
        a1.TwoWheeler = sc.nextBoolean();
        System.out.println("Enter true if you have Four Wheeler");
        a1.fourWheeler = sc.nextBoolean();
        a1.Checking();  

    sc.close();
    }
}

class Apply {
    String model;
    String colour ;
    Boolean TwoWheeler;
    Boolean fourWheeler;
    void Checking() {
        if(TwoWheeler){
            System.out.println("Two wheeler has no reverse geer");
        }
        else{
            System.out.println("No two wheeler");
        }
        if(fourWheeler){
            System.out.println("four  wheeler has reverse geer");
        }
         else{
            System.out.println("No four wheeler");
        }
       
    }
}