package com.company.practice;



import java.util.*;

class Game  {

    private Map map;
    private Player player;

    Game(Map map) {
        this.map=map;
    }

    void addPlayer(Player player) {
        this.player=player;
        player.setMap(map);
        
    }
}

class Position {
    private int x;
    private int y;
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
        if(this.x == ps.getX() && this.y == ps.getY())
            return true;
        else
            return false;
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}

class Map {
    int size;
    char[][] matrix;
    int row;
    int column;

    Map(Scanner sc) throws InvalidMapException {
        this.size=sc.nextInt();
        if (size == 0)
            throw new InvalidMapException("Map size can not be zero");
        matrix = new char[size][size];
        for (int i = 0; i < matrix.length; i++)
            for (int j = 0; j < matrix[0].length; j++) {
                matrix[i][j] = sc.next().charAt(0);
                if (matrix[i][j] != '0' && matrix[i][j] != '1' && matrix[i][j] != 'P')
                    throw new InvalidMapException("Not enough map elements");
            }
        this.row = matrix.length;
        this.column = matrix[0].length;
    }

    int getSize() {
        return size;
    }

    char getValueAt(int x, int y) {
        return matrix[x][y];
    }

    void print() {
        for (int i=0; i<getSize(); i++) {
            for (int j=0; j<getSize(); j++)
                System.out.print(getValueAt(i, j) + " ");
            System.out.println();
        }
    }
}

class MyPlayer implements Player {
    Map map;
    Position ps;

    MyPlayer() {

    }


    public void moveRight() {
        int y = ps.getY() + 1;
        if (y < map.column) {
            if (map.getValueAt(ps.getX(), y) != '1') {
                ps.setY(y);
            }
        }
    }

    public void moveLeft() {
        int y = ps.getY() - 1;
        if (y > 0) {
            if (map.getValueAt(ps.getX(), y) != '1') {
                ps.setY(y);
            }
        }

    }

    public void moveUp() {
        int x = ps.getX() - 1;
        if (x > 0) {
            if (map.getValueAt(x, ps.getY() ) != '1') {
                ps.setX(x);
            }
        }

    }

    public void moveDown() {
        int x = ps.getX() + 1;
        if (x < map.row) {
            if (map.getValueAt(x, ps.getY()) != '1') {
                ps.setX(x);
            }
        }
    }

    @Override
    public void setMap(Map map) {
        this.map=map;
        for(int i=0;i<map.row;i++){
            for(int j=0;j<map.column;j++){
                if(map.getValueAt(i,j)=='P')
                    ps=new Position(i,j);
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
    private static final long serialVersionUID = 7526472295622776147L;
    InvalidMapException(String s) {
        super(s);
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
            System.out.println("Row: " + playerPosition.getY());
            System.out.println("Col: " + playerPosition.getX());
        }
    }
}
