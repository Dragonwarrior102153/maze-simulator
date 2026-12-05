package kozhissery;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.List;

public class Maze {
    private int x;
    private int y;
    private char[][] maze;
    private Random rand;

    public Maze() {
        this.x = 21;
        this.y = 21;
        this.maze = new char[this.x][this.y];
        this.rand = new Random();

        initializeMaze();

    }

    public Maze(int width, int height) {
        if (Math.floorMod(width, 2) == 1 && Math.floorMod(height, 2) == 1 && width <= 101 && height <= 101) {
            this.x = width;
            this.y = height;
        } else {
            this.x = 21;
            this.y = 21;
        }
        this.maze = new char[this.x][this.y];
        this.rand = new Random();

        initializeMaze();

    }

    public Maze(int d) {
        if (Math.floorMod(d, 2) == 1 && d <= 101) {
            this.x = d;
            this.y = d;
        } else {
            this.x = 21;
            this.y = 21;
        }
        this.maze = new char[this.x][this.y];
        this.rand = new Random();

        initializeMaze();
    }

    private void initializeMaze() {
        for (int x = 0; x < this.x; x++) {
            for (int y = 0; y < this.y; y++) {
                this.maze[x][y] = '#';
            }
        }
    }

    public int getHeight() {
        return this.y;
    }

    public int getWidth() {
        return this.x;
    }

    public char[][] getMaze() {
        return this.maze;
    }

    public void setHeight(int y) {
        this.y = y;
    }

    public void setWidth(int x) {
        this.x = x;
    }

    private void makeMaze() {
        int startX = 0;
        int startY = rand.nextInt(this.y);

        this.maze[startX][startY] = 'S';

        int endX = this.x - 1;
        int endY = rand.nextInt(this.y);

        this.maze[endX][endY] = 'F';

        int area = this.x * this.y;
        List<Coordinate> visitedCoordinates = new ArrayList<>();

        visitedCoordinates.add(new Coordinate(startX, startY));

    }

    private makeRoute(){
        if()
    }

    @Override
    public String toString() {
        return Arrays.toString(this.maze);
    }
}
