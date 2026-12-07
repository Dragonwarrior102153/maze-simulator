package kozhissery;

public class Main {
    public static void main(String[] args) {
        Maze maze = new Maze(11, 21);
        System.out.println(maze.toString());
        DFS dfs = new DFS(maze);
        dfs.startDfs();
        System.out.println(maze.toString());
    }
}