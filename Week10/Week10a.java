import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

class Week10a{
	public static void main(String[] args){//} throws FileNotFoundException{
		try{
			Scanner input = new Scanner(new File("input.txt"));
		}
		catch(FileNotFoundException ex){
			System.out.println("File does not exist.");
		}
	}
}