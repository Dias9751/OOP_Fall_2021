import java.util.ArrayList;
import java.util.Collections;

public class Test{
	public static void main(String[] args){
		Stack<Integer> stack = new Stack<>();
		stack.push(1);
		stack.push(2);
		stack.push(3);

		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());

		//Student s1
	}

	static <E extends Comparable<E>> void sort(ArrayList<E> list){
		Collections.sort(list);
	}
}



class Stack<E>{
	ArrayList<E> elements;
	
	Stack(){
		elements = new ArrayList<>();
	}

	void push(E x){
		elements.add(x);
	}

	E pop(){
		E top = elements.get(elements.size()-1);
		elements.remove(elements.size()-1);
		return top;		
	}
}

class Student implements Comparable<Student>{
	String name;
	int id;

	Student(String n){name=n;}

	public int compareTo(Student other){
		return this.name.compareTo(other.name);
	}
}

