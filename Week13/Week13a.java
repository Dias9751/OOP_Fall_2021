import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;

public class Week13a{
	public static void main(String[] args) {
		List<Student> list = new ArrayList<>();
		list.add(new Student("Abay", 123));
		list.add(new Student("Zere", 567));
		list.add(new Student("Marzhan", 345));
		list.add(new Student("Berik", 007));

		System.out.println(list);
		Collections.sort(list);
		System.out.println(list);
		Collections.sort(list, new StudentComparator());
		System.out.println(list);
	}
}

class Student implements Comparable<Student>{
	String name;
	int id;
	Student(String name, int id){
		this.name = name;
		this.id = id;
	}
	public String toString(){
		return this.id + ": " + this.name;
	}

	public int compareTo(Student other){
		return this.name.compareTo(other.name);
	}
}

class StudentComparator implements Comparator<Student>{
	public int compare(Student s1, Student s2){
		if(s1.id > s2.id)
			return 1;
		else if(s1.id == s2.id)
			return 0;
		else
			return -1;
	}
}
