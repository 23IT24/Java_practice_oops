class Spotify extends Thread{
    public void run(){
        for(int i=0;i<2;i++){
            System.out.println("Songs");
            System.out.println("Duration");
            System.out.println("Lyrics");
        }
    }
}


public class Thread2 {
    public static void main(String[]args){
    Spotify s1=new Spotify();
    Spotify s2=new Spotify();
    Spotify s3=new Spotify();

    
    s1.start();
    s2.start();
    s3.start();
}
}

