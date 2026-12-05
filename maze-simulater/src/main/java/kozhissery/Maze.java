package kozhissery;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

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
        int startX = 1;
        int startY = rand.nextInt(this.y);

        this.maze[startX][startY] = 'S';

        int endX = this.x - 2;
        int endY = rand.nextInt(this.y);

        this.maze[endX][endY] = 'F';

        List<Coordinate> visitedCoordinates = new ArrayList<>();

        visitedCoordinates.add(new Coordinate(startX, startY));
        visitedCoordinates.add(new Coordinate(endX, endY));

        int routeStartX = rand.nextInt(this.x);
        int routeStartY = rand.nextInt(this.y);

        Coordinate startingCoordinate = new Coordinate(routeStartX, routeStartY);

        makeRoute(visitedCoordinates, startingCoordinate);
    }

    private void makeRoute(List<Coordinate> visitedCoordinates, Coordinate currentPos) {
        if (visitedCoordinates.size() < (this.x - 1) / 2 * (this.y - 1) / 2) {
            visitedCoordinates.add(currentPos);

            List<Coordinate> neighbors = new ArrayList<>();
            Coordinate toCheck = new Coordinate(currentPos.xPos() + 2, currentPos.yPos());

            if (currentPos.xPos() + 2 <= this.x - 1 && !visitedCoordinates.contains(toCheck)) {
                neighbors.add(toCheck);
            }
            toCheck = new Coordinate(currentPos.xPos() - 2, currentPos.yPos());
            if (currentPos.xPos() - 2 >= 0 && !visitedCoordinates.contains(toCheck)) {
                neighbors.add(toCheck);
            }
            toCheck = new Coordinate(currentPos.xPos(), currentPos.yPos() - 2);
            if (currentPos.yPos() - 2 >= 0 && !visitedCoordinates.contains(toCheck)) {
                neighbors.add(toCheck);
            }
            toCheck = new Coordinate(currentPos.xPos(), currentPos.yPos() + 2);
            if (currentPos.yPos() + 2 <= this.y - 1 && !visitedCoordinates.contains(toCheck)) {
                neighbors.add(toCheck);
            }

            if (neighbors.size() == 0) {

            }

            Coordinate randNeighbor = neighbors.get(rand.nextInt(neighbors.size()));
            if (randNeighbor.xPos() == currentPos.xPos()) {
                if (randNeighbor.yPos() > currentPos.yPos()) {
                    this.maze[currentPos.xPos()][currentPos.yPos() + 1] = ' ';
                } else {
                    this.maze[currentPos.xPos()][currentPos.yPos() - 1] = ' ';
                }
            } else {
                if (randNeighbor.xPos() > currentPos.xPos()) {
                    this.maze[currentPos.xPos() + 1][currentPos.yPos()] = ' ';
                } else {
                    this.maze[currentPos.xPos() - 1][currentPos.yPos()] = ' ';
                }
            }

            makeRoute(visitedCoordinates, randNeighbor);
        }
    }

    @Override
    public String toString() {
        return Arrays.toString(this.maze);
    }
}
