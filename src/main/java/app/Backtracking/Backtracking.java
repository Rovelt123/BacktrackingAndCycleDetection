package app.Backtracking;


public class Backtracking {
    static final int N = 6;

    static int[][] maze = {
            {1, 0, 1, 1, 1, 0},
            {1, 1, 1, 0, 1, 0},
            {0, 0, 1, 0, 1, 1},
            {0, 1, 1, 1, 0, 1},
            {0, 1, 0, 0, 0, 1},
            {0, 1, 1, 1, 1, 1}
    };

    static int[][] path = new int[N][N];

    public static void main(String[] args) {
        if (solveMaze(0, 0)) {
            printPath();
        } else {
            System.out.println("Ingen løsning fundet.");
        }
    }

    // TODO: Implementer denne metode
    static boolean solveMaze(int row, int col) {

        boolean outOfBounds = row < 0 || col < 0 || row >= N || col >= N;

        if (outOfBounds) {
            return false;
        }

        boolean wall = maze[row][col] == 0;
        boolean alreadyVisited = path[row][col] == 1;

        if (wall || alreadyVisited) {
            return false;
        }

        path[row][col] = 1;

        if (row == N - 1 && col == N - 1) {
            return true;
        }

        for (int i = 0; i < 4; i++) {
            switch (i){
                case 0-> {
                    if (solveMaze(row+1, col)){
                        return true;
                    }
                }
                case 1 -> {
                    if (solveMaze(row, col+1)) {
                        return true;
                    }
                }
                case 2 -> {
                    if (solveMaze(row-1, col)) {
                        return true;
                    }
                }
                case 3 -> {
                    if (solveMaze(row, col-1)) {
                        return true;
                    }
                }
                default -> {
                    return false;
                }
            }
        }


        path[row][col] = 0;
        return false;
    }

    static void printPath() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(path[i][j] + " ");
            }
            System.out.println();
        }
    }
}
