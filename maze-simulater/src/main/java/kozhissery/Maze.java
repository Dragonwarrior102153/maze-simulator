package kozhissery;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Maze {
    private int x;
    private int y;
    private String[][] maze;
    private Random rand;

    public Maze() {
        this.x = 21;
        this.y = 21;
        this.maze = new String[this.x][this.y];
        this.rand = new Random();

        initializeMaze();
        makeMaze();
    }

    public Maze(int width, int height) {
        // had this inside the if statement but it was too long so i seperated this part
        boolean sizeCheck = width <= 101 && height <= 101 && 5 <= width && 5 <= height;
        if (Math.floorMod(width, 2) == 1 && Math.floorMod(height, 2) == 1 && sizeCheck) {
            this.x = width;
            this.y = height;
        } else {
            this.x = 21;
            this.y = 21;
        }
        this.maze = new String[this.x][this.y];
        this.rand = new Random();

        initializeMaze();
        makeMaze();
    }

    public Maze(int d) {
        if (Math.floorMod(d, 2) == 1 && d <= 101 && 5 <= d) {
            this.x = d;
            this.y = d;
        } else {
            this.x = 21;
            this.y = 21;
        }
        this.maze = new String[this.x][this.y];
        this.rand = new Random();

        initializeMaze();
        makeMaze();
    }

    private void initializeMaze() {
        for (int x = 0; x < this.x; x++) {
            for (int y = 0; y < this.y; y++) {
                this.maze[x][y] = "██";
            }
        }
    }

    public int getHeight() {
        return this.y;
    }

    public int getWidth() {
        return this.x;
    }

    public String[][] getMaze() {
        return this.maze;
    }

    private void makeMaze() {
        Coordinate startingCoordinate = new Coordinate(1, 1);

        List<Coordinate> visitedCoordinates = new ArrayList<>();
        makeRoute(visitedCoordinates, startingCoordinate);

        this.maze[1][1] = "S ";
        this.maze[this.x - 2][this.y - 2] = " F";
    }

    private void makeRoute(List<Coordinate> visitedCoordinates, Coordinate currentPos) {
        if (visitedCoordinates.size() < (this.x - 1) / 2 * (this.y - 1) / 2) {
            visitedCoordinates.add(currentPos);
            this.maze[currentPos.xPos()][currentPos.yPos()] = "  ";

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

            if (neighbors.isEmpty()) {
                return;
            }
            while (!neighbors.isEmpty()) {
                Coordinate randNeighbor = neighbors.get(rand.nextInt(neighbors.size()));
                neighbors.remove(randNeighbor);
                if (visitedCoordinates.contains(randNeighbor)) {
                    continue;
                }
                if (randNeighbor.xPos() == currentPos.xPos()) {
                    if (randNeighbor.yPos() > currentPos.yPos()) {
                        this.maze[currentPos.xPos()][currentPos.yPos() + 1] = "  ";
                    } else {
                        this.maze[currentPos.xPos()][currentPos.yPos() - 1] = "  ";
                    }
                } else {
                    if (randNeighbor.xPos() > currentPos.xPos()) {
                        this.maze[currentPos.xPos() + 1][currentPos.yPos()] = "  ";
                    } else {
                        this.maze[currentPos.xPos() - 1][currentPos.yPos()] = "  ";
                    }
                }

                makeRoute(visitedCoordinates, randNeighbor);
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder mazeResult = new StringBuilder();
        for (int row = 0; row < this.x; row++) {
            for (int col = 0; col < this.y; col++) {
                mazeResult.append(this.maze[row][col]);
            }
            mazeResult.append("\n");
        }

        return mazeResult.toString();
    }
}
