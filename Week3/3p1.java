
class Student1{
    static String University = "KBTU";
    int id;
    float GPA;
    Student1(){}
    Student1(String U, int I, float G) {
        University = U;
        id= I;
        GPA= G;
    }
    void showall(){
        System.out.println(University + " " + id + " " + GPA);
    }
}


class Student {
    public static void main(String[] args) {
        java.util.Random r1= new java.util.Random();
        int x = r1.nextInt(1000000000);
        Student1 s1 = new Student1("AUES", x, 3.78f);
        s1.showall();
    }
    
}
