# Maze Simulator

A Java console application that randomly generates a maze and solves it using depth-first search. The maze is printed to the terminal before and after solving, with `S` marking the start, `F` the finish, and `-` the explored path.

## Motivation

I wanted to continue learning Java and applying it through algorithm-heavy projects rather than ui-heavy projects. Also, I wanted to try dfs and similar algorithms myself, so this project was the perfect way to do so. 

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

<img width="287" height="322" alt="image" src="https://github.com/user-attachments/assets/017b2e1a-3165-4fba-a135-7de9f5a20e99" />

<img width="271" height="318" alt="image" src="https://github.com/user-attachments/assets/87b352ea-5643-4be5-86c9-ff48b469737e" />

