import java.util.*;         // бұл тест мап толық болмаса толық емес деп шығара алмайды, тағы да егер мап 0 ға тең болса мап 0 ға тең болмауы керек деп шығара алмайды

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
    int cnt;

    Map(Scanner sc) throws InvalidMapException {
        this.size=sc.nextInt();
        this.cnt = 0;
        if (size == 0){
            cnt++;
            throw new InvalidMapException("Map size can not be zero");
        }
        matrix = new char[size][size];
        for (int i = 0; i < matrix.length; i++){
            for (int j = 0; j < matrix[0].length; j++) {
                matrix[i][j] = sc.next().charAt(0);
                if (matrix[i][j] != '0' && matrix[i][j] != '1' && matrix[i][j] != 'P'){
                    cnt ++;
                    throw new InvalidMapException("Not enough map elements");
                }
            }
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
        System.out.println(ps.getX() + " " + ps.getY());
    }

    public void moveLeft() {
        int y = ps.getY() - 1;
        if (y >= 0) {
            if (map.getValueAt(ps.getX(), y) != '1') {
                ps.setY(y);
            }
        }
        System.out.println(ps.getX() + " " + ps.getY());
    }

    public void moveUp() {
        int x = ps.getX() - 1;
        if (x >= 0) {
            if (map.getValueAt(x, ps.getY() ) != '1') {
                ps.setX(x);
            }
        }
        System.out.println(ps.getX() + " " + ps.getY());
    }

    public void moveDown() {
        int x = ps.getX() + 1;
        if (x < map.row) {
            if (map.getValueAt(x, ps.getY()) != '1') {
                ps.setX(x);
            }
        }
        System.out.println(ps.getX() + " " + ps.getY());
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

    int getX1(){
        return ps.getX();
    }

    int getY1(){
        return ps.getY();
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
        /*int size;
        char[][] matrix;
        int row;
        int column;
        Player player = new MyPlayer();
        Scanner input = new Scanner(System.in);
        
        try {
            Map m = new Map(input);
            size = input.nextInt();
            matrix = new char[size][size];
            for (int i = 0; i < matrix.length; i++){
                for (int j = 0; j < matrix[0].length; j++) {
                    matrix[i][j] = input.next().charAt(0);
                }
            }
            for (int i = 0; i < matrix.length; i++){
                for (int j = 0; j < matrix[0].length; j++) {
                    if (matrix[i][j] == 'P'){
                        Position p = new Position(i, j);
                    }
                }
            }
        }
        catch (Exception e){}*/


        Player player = new MyPlayer();
        Scanner input = new Scanner(System.in);
        try {
            Map m = new Map(input);
            player.setMap(m);
        }
        catch (Exception e){}

        String moves = input.next();
        char move;
            for(int i=0; i<moves.length(); i++){
                move = moves.charAt(i);
                if (move == 'R') player.moveRight();
                else if (move == 'L') player.moveLeft();
                else if (move == 'D') player.moveDown();
                else if (move == 'U') player.moveUp();     
            }
            // Determine the final position of the player after completing all the moves above
            Position playerPosition = player.getPosition();
            System.out.println("Player final position");
            System.out.println("Row: " + playerPosition.getX());
            System.out.println("Col: " + playerPosition.getY());
        
    }
}
