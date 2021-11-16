public class Stacks{
	public static void main(String[] args) {
		StackOfIntegers numbers = new StackOfIntegers();
		
		numbers.push(1);
		numbers.push(2);
		numbers.push(3);

		System.out.println(numbers.pop());
		System.out.println(numbers.pop());
		System.out.println(numbers.pop());

		StackOfStrings words = new StackOfStrings();
		
		words.push("abc");
		words.push("def");
		words.push("XYZ");

		System.out.println(words.pop());
		System.out.println(words.pop());
		System.out.println(words.pop());

		Stack<Double> g1 = new Stack<Double>();
		
		g1.push(2.23);
		g1.push(345.234);
		g1.push(7897.213424);

		System.out.println(g1.pop());
		System.out.println(g1.pop());
		System.out.println(g1.pop());

		Stack<Student> g2 = new Stack<Student>();
		
		g2.push(new Student("Abai"));
		g2.push(new Student("Daulet"));
		g2.push("Zere");

		System.out.println(g2.pop());
		System.out.println(g2.pop());
		System.out.println(g2.pop());
	}
}

class Student{
	String name;
	Student(String n){name=n;}
	public String toString(){return name;}
}

class Stack<T>{
	T[] elements;
	int size;

	Stack(){
		elements = (T[])new Object[10];
		size = 0;
	}

	void push(T x){
		elements[size++] = x;
	}

	T pop(){
		return elements[--size];
	}
}

class StackOfIntegers{
	int[] elements;
	int size;

	StackOfIntegers(){
		elements = new int[10];
		size = 0;
	}

	void push(int x){
		elements[size++] = x;
	}

	int pop(){
		return elements[--size];
	}
}

class StackOfStrings{
	String[] elements;
	int size;

	StackOfStrings(){
		elements = new String[10];
		size = 0;
	}

	void push(String x){
		elements[size++] = x;
	}

	String pop(){
		return elements[--size];
	}
}