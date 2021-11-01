public class this_and_super {
    public static void main(String args[]){
        B obj = new B();
        obj.display();
    }
}

public class A{
    int number=11;
}

public class B extends A{
    int number=33;
    public void display(){
        System.out.println(number);
        System.out.println(this.number);
        System.out.println(super.number);
    }
}