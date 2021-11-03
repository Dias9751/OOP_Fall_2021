import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

class CheckedExceptions{
	public static void main(String[] args){
		
		Object[] objects = new Object[5];
		
		System.out.println(objects[0]);
		
		System.out.println(objects[6].toString());
	}

	public void openFile(String filename)
			throws FileNotFoundException{
		Scanner fileIn = new Scanner(new File(filename));
	}

}