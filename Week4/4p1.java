import java.util.Scanner;
import java.util.Random;

class University{
    public String name;
    public int id;
    double gpa;
    public String specialty;
    University(){}
    
    void getInformation(String n, int i, double gp, String it){
        name = n;
        id = i;
        gpa= gp;
        specialty = it;
    }

}

class Week4p{
    public static void main(String[] args) {
        University students = new University();
        Scanner names = new Scanner(System.in);
        String n;
        n= names.next();
        
        Random r = new Random();
        int rand = r.nextInt(100000);
        double g = r.nextDouble();

        students.getInformation(n, rand, g, "IT");

        System.out.println(students.name + " " + students.id + " " + students.gpa + " " + students.specialty);
    }
}