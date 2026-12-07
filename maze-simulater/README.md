# Maze Simulator

A Java console application that randomly generates a maze and solves it using depth-first search. The maze is printed to the terminal before and after solving, with `S` marking the start, `F` the finish, and `-` the explored path.

## Motivation

I wanted to continue learning Java and applying it through algorithm-heavy projects rather than ui-heavy projects. Also, I wanted to try dfs myself.

## Requirements

- Java 17
- Maven

## Run

### Through the code

```powershell
mvn compile
java -cp target/classes kozhissery.Main
```

### Through the executable

- Extract the zip file
- Open the directory in powershell
- run ./MazeSimulator

The program first prints the generated maze, then displays its DFS solution path.
