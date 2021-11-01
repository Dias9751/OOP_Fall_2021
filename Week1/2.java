import java.util.*;
class MyProgramm{
    public static void main (String [] args) {
        int x=5;
        System.out.println(++x);
        System.out.print(x);

        Scanner input = new Scanner(System.in);
        int y = input.nextInt();

        String str = input.next();

        System.out.println(x+y+str);
        System.out.println(str+x+y);

        for (int i=0; i<10; i++){
            if (i%2==0){
                System.out.println(i);
            }
        }


    }
}