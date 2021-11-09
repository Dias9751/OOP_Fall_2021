public class Test{
	public static void main(String[] args) {
		House h1 = new House();
		DweHouse h2 = new DweHouse(4);
		DweHouse h3 = new DweHouse(3);

		System.out.println(h2.compareTo(h3));
		Collections.sort(houses);
	}
}

interface Movable{
	void move();
}

class House{
	int numberOfRooms;
}

class DweHouse extends House implements Movable, Comparable{
	DweHouse(int r){this.numberOfRooms = r;}
	public void move(){
		System.out.println("Moving house ...");
	}
	public int compareTo(Object other){
		if(this.numberOfRooms > ((DweHouse)other).numberOfRooms)
			return 1;
		else if(this.numberOfRooms < ((DweHouse)other).numberOfRooms)
			return -1;
		else
			return 0;
	}
}

class A{}

