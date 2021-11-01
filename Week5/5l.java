class Student{
	private String name;
	public String id;
	private double gpa;
	String specialty;

	Student(String n){
		name = n;
	}

	public double getGPA(){return gpa;}
	public void setGPA(double g){gpa = g;}

	static void changeNumber(int a){ // a = x = 5
		a = 10;
	}

	static void changeName(Student s){ // s = s1
		s.name = "Almas";
	}

	public String getName(){
		return "Student: " + name;
	}

	public void printStudent(){
		System.out.println("Student: " + name);
	}
}

class Week5a{
	public static void main(String[] args) {
		Student s1 = new Student("A");
		//System.out.println(s1.name);
		//System.out.println(s1.specialty);
		//System.out.println(s1.gpa);
		//System.out.println(s1.getGPA());

		//double d = s1.getGPA();

		//s1.gpa = 4.0;
		s1.setGPA(3.5);
		//System.out.println(s1.gpa);
		//System.out.println(s1.getGPA());

		int x = 5;
		// System.out.println(x);
		// Student.changeNumber(x);
		// System.out.println(x);

		// System.out.println(s1.name);
		// Student.changeName(s1);
		// System.out.println(s1.name);

		int[] arr = new int[10];                  // 0
		Student[] students = new Student[10];     // null

		//System.out.println(arr[2]);
		//System.out.println(students[10]);

		students[0] = new Student("Abay");
		students[1] = new Student("Zere");
		//System.out.println(students[0].getName());
		//System.out.println(students[1].getName());
		// System.out.println(students[2].printStudent()); // error
		//System.out.println(students[2].getName());

		for(int i=2; i<students.length; i++){
			students[i] = new Student("XXX");
		}

		for(int i=0; i<students.length; i++){
			System.out.println(students[i].getName());
		}
	}
}
