import java.util.*;
import java.io.*;


class Game  {
    Map m;
    Player p;
    Position ps;

    Game(Map m) {
        this.m = m;
    }

    void setMap(Map m) {
        this.m = m;
        for(int i=0;i<m.n;i++){
            for(int j=0;j<m.n;j++){
                if(m.getValueAt(i,j) == 'P')
                    ps=new Position(i, j);
            }
        }
    }

    void addPlayer(Player p) {
        this.p = p;
        p.setMap(m);
        
    }
    /*
    public static void main(String[] args) {

        Player player = new MyPlayer();

        Scanner in = new Scanner(System.in);
        String game = in.next();
        try {
            Map m = new Map(in);
            player.setMap(m);
            String way = in.next();
            char way_q;
            for(int i=0; i<way.length(); i++){
                way_q = way.charAt(i);
                if (way_q == 'R') player.moveRight();
                else if (way_q == 'L') player.moveLeft();
                else if (way_q == 'D') player.moveDown();
                else if (way_q == 'U') player.moveUp();     
            }

            Position playerPosition = player.getPosition();
            System.out.println("Player final position:\n" + "Row: " + playerPosition.getX() + "\nCol: " + playerPosition.getY());
        }
        catch (Exception e){}
    }*/

}

class Map {
    int n;
    char[][] a;
    int cnt;

    Map(Scanner in) throws InvalidMapException {
        this.n = in.nextInt();
        this.cnt = 0;
        if (n == 0){
            cnt++;
            throw new InvalidMapException("Map size can not be zero");
        }
        a = new char[n][n];
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++) {
                a[i][j] = in.next().charAt(0);
                if (a[i][j] != '0' && a[i][j] != '1' && a[i][j] != 'P'){
                    cnt ++;
                    throw new InvalidMapException("Not enough map elements");
                }
            }
        }
    }

    int getSize() {
        return n;
    }

    char getValueAt(int x, int y) {
        return a[x][y];
    }

    void print() {
        for (int i=0; i<n; i++) {
            for (int j=0; j<n; j++)
                System.out.print(a[i][j] + " ");
            System.out.println();
        }
    }
}


class MyPlayer implements Player {
    Map m;
    Position ps;

    MyPlayer() {}

    public void moveRight() {
        int y = ps.getY() + 1;
        if (y < m.n) {
            if (m.getValueAt(ps.getX(), y) != '1') {
                ps.setY(y);
            }
        }
        //System.out.println(ps.getX() + " " + ps.getY());
    }

    public void moveLeft() {
        int y = ps.getY() - 1;
        if (y >= 0) {
            if (m.getValueAt(ps.getX(), y) != '1') {
                ps.setY(y);
            }
        }
        //System.out.println(ps.getX() + " " + ps.getY());
    }

    public void moveUp() {
        int x = ps.getX() - 1;
        if (x >= 0) {
            if (m.getValueAt(x, ps.getY() ) != '1') {
                ps.setX(x);
            }
        }
        //System.out.println(ps.getX() + " " + ps.getY());
    }

    public void moveDown() {
        int x = ps.getX() + 1;
        if (x < m.n) {
            if (m.getValueAt(x, ps.getY()) != '1') {
                ps.setX(x);
            }
        }
        //System.out.println(ps.getX() + " " + ps.getY());
    }

    @Override
    public void setMap(Map m) {
        this.m = m;
        for(int i=0; i < m.n; i++){
            for(int j=0; j < m.n; j++){
                if(m.getValueAt(i,j) == 'P')
                    ps = new Position(i, j);
            }
        }
    }

    @Override
    public Position getPosition() {
        return ps;
    }               
}

interface Player {
    void moveRight();
    void moveLeft();
    void moveUp();
    void moveDown();
    void setMap(Map map);
    Position getPosition();
}


class InvalidMapException extends Exception {
    InvalidMapException(String s) {
        super(s);
    }
}

class Position {
    int x;
    int y;

    Position(int x, int y) {
        this.x=x; this.y=y;
    }

    void setX(int x) {
        this.x=x;
    }

    void setY(int y) {
        this.y=y;
    }

    int getX() {
        return x;
    }

    int getY() {
        return y;
    }

    boolean equals(Position ps) {
        if(this.x == ps.getX() && this.y == ps.getY()) return true;
        else return false;
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}

public class Solution{
	public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String className = input.nextLine();
        
        // Checking the implementation of the Position class
        if(className.equals("Position")){
            Position p1 = new Position(input.nextInt(), input.nextInt());
            System.out.println(p1);
            p1.setX(5);
            System.out.println(p1.getX());
            
            Position p2 = new Position(5, 10);
            System.out.println(p1.equals(p2));            
        }
        
        // Checking the implementation of the Map class
        else if(className.equals("Map")){
            try{
                Map map = new Map(input);
                map.print();
                int size = map.getSize();
                System.out.println(size);		
                System.out.println(map.getValueAt(size/2, size/2)); 
            }
            catch(Exception e){}
        }
        
        // Checking the Player interface and the MyPlayer class
        else if(className.equals("Player")){
            Player player = new MyPlayer();
            System.out.println(Player.class.isInterface());  
            System.out.println(player instanceof Player);
            System.out.println(player instanceof MyPlayer);
        }
        
        // Checking the InvalidMapException class
        else if(className.equals("Exception")){
            try{
                throw new InvalidMapException("Some message");
            }
            catch(InvalidMapException e){
                System.out.println(e.getMessage());
            }
        }
        
        // Checking the Game class and all of its components
        else if(className.equals("Game")){
            
            // Initialize player, map, and the game
            Player player = new MyPlayer();
            Game game = null;

            try{
                game = new Game(new Map(input));
            }
            catch(InvalidMapException e){ // custom exception
                System.out.println(e.getMessage());
                System.exit(0);
            }

            game.addPlayer(player);

            // Make the player move based on the commands given in the input
            String moves = input.next();
            char move;
            for(int i=0; i<moves.length(); i++){
                move = moves.charAt(i);
                switch(move){
                    case 'R':
                        player.moveRight();
                        break;
                    case 'L':
                        player.moveLeft();
                        break;
                    case 'U':
                        player.moveUp();
                        break;
                    case 'D':
                        player.moveDown();
                        break;
                }
            }

            // Determine the final position of the player after completing all the moves above
            Position playerPosition = player.getPosition();
            System.out.println("Player final position");
            System.out.println("Row: " + playerPosition.getX());
            System.out.println("Col: " + playerPosition.getY());
        }
	}
}
