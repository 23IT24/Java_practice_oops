interface Parent1 {
    void eyecolor();
}

interface Parent2 {
    void haircolor();
}

class Original implements Parent1, Parent2 {

    public void eyecolor() {
        System.out.println("Eye Color: Black");
    }

    public void haircolor() {
        System.out.println("Hair Color: Brown");
    }
}

public class Mul_inheritance {
    public static void main(String[] args) {

        Original a1 = new Original();

        a1.eyecolor();
        a1.haircolor();
    }
}