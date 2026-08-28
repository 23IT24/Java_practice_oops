public class Sum_of_d {
    public static void main(String[] args){
           Sum2 n1=new Sum2(234);
           System.out.print(n1);
    }
}

class Sum2{
    int num;
    Sum2(int x){
        this.num=x;
        int temp=num;
        int count=0;
        while(temp!=0){
            int digit=temp%10;
            count=count+digit;
            temp=temp/10;
        }
    }
}
