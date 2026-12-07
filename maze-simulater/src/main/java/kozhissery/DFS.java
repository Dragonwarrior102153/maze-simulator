package kozhissery;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DFS {
    private Maze maze;
    private boolean endFound;
    private Random rand;

    public DFS(Maze maze) {
        this.maze = maze;
        this.endFound = false;
        this.rand = new Random();
    }

    public void startDfs() {
        List<Coordinate> visitedCoordinates = new ArrayList<>();
        Coordinate start = new Coordinate(1, 1);

        dfsAlgorithm(visitedCoordinates, start);
    }

    private void dfsAlgorithm(List<Coordinate> visitedCoordinates, Coordinate currentPos) {
        if (!this.endFound) {
            visitedCoordinates.add(currentPos);
            boolean checkForStart = this.maze.getMaze()[currentPos.xPos()][currentPos.yPos()].equals("S ");
            boolean checkForEnd = this.maze.getMaze()[currentPos.xPos()][currentPos.yPos()].equals(" F");
            if (!(checkForEnd || checkForStart)) {
                this.maze.getMaze()[currentPos.xPos()][currentPos.yPos()] = "- ";
            }
            if (checkForEnd) {
                this.endFound = true;
                return;
            }

            int xPos = currentPos.xPos();
            int yPos = currentPos.yPos();

            List<Coordinate> neighbors = new ArrayList<>();

            Coordinate toCheck = new Coordinate(xPos + 1, yPos);
            String cell = this.maze.getMaze()[xPos + 1][yPos];
            if ((cell.equals("  ") || cell.equals(" F")) && !visitedCoordinates.contains(toCheck)) {
                neighbors.add(new Coordinate(xPos + 1, yPos));
            }
            cell = this.maze.getMaze()[xPos - 1][yPos];
            toCheck = new Coordinate(xPos - 1, yPos);
            if ((cell.equals("  ") || cell.equals(" F")) && !visitedCoordinates.contains(toCheck)) {
                neighbors.add(new Coordinate(xPos - 1, yPos));
            }
            toCheck = new Coordinate(xPos, yPos - 1);
            cell = this.maze.getMaze()[xPos][yPos - 1];
            if ((cell.equals("  ") || cell.equals(" F")) && !visitedCoordinates.contains(toCheck)) {
                neighbors.add(new Coordinate(xPos, yPos - 1));
            }
            toCheck = new Coordinate(xPos, yPos + 1);
            cell = this.maze.getMaze()[xPos][yPos + 1];
            if ((cell.equals("  ") || cell.equals(" F")) && !visitedCoordinates.contains(toCheck)) {
                neighbors.add(new Coordinate(xPos, yPos + 1));
            }

            if (neighbors.isEmpty()) {
                return;
            }
            while (!neighbors.isEmpty() && !this.endFound) {
                Coordinate randNeighbor = neighbors.get(rand.nextInt(neighbors.size()));
                neighbors.remove(randNeighbor);
                if (!visitedCoordinates.contains(randNeighbor)) {
                    dfsAlgorithm(visitedCoordinates, randNeighbor);
                }
            }
        }
    }
}
