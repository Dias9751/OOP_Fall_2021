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

    public static void main(String[] args) {

        Player player = new MyPlayer();
        Scanner in = new Scanner(System.in);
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
    }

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
        System.out.println(s);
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
        return x + " " + y;
    }
}
/*
public class Solution{

    public static void main(String[] args) {
    
        Player player = new MyPlayer();
        Scanner in = new Scanner(System.in);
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
    }
}
*/
