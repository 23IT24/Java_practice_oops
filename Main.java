import java.util.Scanner;
class Sum {
    void addition(int x){
        int sum=0;
        int temp=x;
        while(temp>0){
            int digit=temp%10;
            sum=sum+digit;
            temp=temp/10;
        }

    }
}

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number:");
        int num=sc.nextInt();

        Sum a=new Sum();
        a.addition(num);

        System.out.print("sum of digits are:"+a);

        sc.close();
    }
}
