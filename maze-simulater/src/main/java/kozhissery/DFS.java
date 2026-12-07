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

    private boolean validateCell(String cell) {
        return cell.equals("  ") || cell.equals(" F");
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

            Coordinate toCheck;
            String cell;
            int[][] neighboringDistance = new int[][] { { 1, 0 }, { 0, 1 }, { -1, 0 }, { 0, -1 } };
            for (int i = 0; i < 4; i++) {
                toCheck = new Coordinate(xPos + neighboringDistance[i][0], yPos + neighboringDistance[i][1]);
                cell = this.maze.getMaze()[xPos + neighboringDistance[i][0]][yPos + neighboringDistance[i][1]];
                if (validateCell(cell)) {
                    neighbors.add(toCheck);
                }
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
