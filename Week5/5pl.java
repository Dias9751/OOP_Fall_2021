class St1{
    public String  n;
    St1(String name){
        n = name;
    }
    public String getName(){
        return n;

    }
}


class Cours {
    public static void main(String[] args) {
        /*
        String[] name = new String[7];
        String[] names = new String[7];
        for (int i=0;i<7; i++){
            name[i]= new String("someone");
        }
        for (int i=0;i<names.length; i++){
            names[i]= new String("someone");
        }

        name[0] = new String("A");
        name[1] = new String("B");
        name[2] = new String("C");
        name[3] = new String("D");
        name[4] = new String("Z");
        names[3] = new String("A");

        for (int i=0;i<7; i++){
            System.out.print(name[i]+ " ");
        }
        System.out.println( " ");
        for (int i=0;i<names.length; i++){
            System.out.print(names[i]+ " ");
        }*/
        St1[] name = new St1[7];
        for (int i=0;i<name.length; i++){
            name[i]= new St1("someone");
        }
    
        final St1[] names = new St1[7];
        for (int i=0;i<names.length; i++){
            names[i]= new St1("someones");
        }
        name[0] = new St1("A");
        name[1] = new St1("B");
        name[2] = new St1("C");
        name[3] = new St1("D");
        name[4] = new St1("Z");
        names[3] = new St1("A");
        names [2]= new St1("A");
        names [0]= new St1("Z");
         
        /*for (int i=0;i<name.length; i++){
            System.out.print(  name[i].getName()+ " ");
        }
        System.out.println( " ");

        for (int i=0;i<names.length; i++){
            System.out.print(names[i].getName()+ " ");
        }
*/
        int cnt=0;
        for (int i=0;i<name.length; i++){
            for (int j=0;j<names.length; j++){
                if (name[i].getName()==names[j].getName()) cnt++;
            }
            if (cnt > 0) System.out.println (name[i].getName() + " "  + cnt);
            cnt=0;
            System.out.println(" ");
        }
    }
}
