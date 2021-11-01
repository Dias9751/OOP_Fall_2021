
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
 
// здесь мы покажем разницу между методами, которые копируют Array в ArrayList
class ArrayToArrayList {
 
    public static void main(String[] args) {
        String[] arrayOfStrings = {"1", "2", "3", "4"};
        List<String> listOfStrings = new ArrayList<String>();
        
        // возвращает массив в виде списка
        // любое изменение в массиве приведет к изменению в списке ArrayList
        listOfStrings = Arrays.asList(arrayOfStrings);
       
        for (String str : listOfStrings)
            System.out.print(" " + str);
        // изменяем элемент в массиве и видим, что элемент также меняется и в списке.
        arrayOfStrings[0] = "5";
        
        for (String str : listOfStrings)
            System.out.print(" " + str);
        
        // код ниже выбросит java.lang.UnsupportedOperationException, потому что
        // Arrays.asList() возвращает список фиксированного размера. Этот размер зависит от размера исходного массива
        //listOfStrings.add("5");
 
        listOfStrings = new ArrayList<String>();
 
        Collections.addAll(listOfStrings, arrayOfStrings);
        
        listOfStrings.add("5");
        arrayOfStrings[0] = "1";
        
        for (String str : listOfStrings)
            System.out.print(" " + str);
 
    }
 
}



