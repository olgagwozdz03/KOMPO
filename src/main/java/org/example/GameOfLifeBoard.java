package org.example;

import java.util.Random;

public class GameOfLifeBoard {
    private boolean[][] board;
    private int rows;
    private int cols;

    // Tworzenie planszy o podanych wymiarach (rows, cols)
    public GameOfLifeBoard(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.board = new boolean[rows][cols];
        Random random = new Random();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                board[i][j] = random.nextBoolean();
            }
        }
    }

    // Twozrenie planszy bez losowych wartosci do testow
    public GameOfLifeBoard(boolean[][] initialState, int row, int col) {
        this.rows = row;
        this.cols = col;
        this.board = new boolean[row][col];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                this.board[i][j] = initialState[i][j];
            }
        }
    }

    public boolean[][] getBoard() {
        boolean[][] copy = new boolean[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                copy[i][j] = board[i][j];
            }
        }
        return copy;
    }


    public void doStep(int row, int col) {
        boolean[][] newBoard = new boolean[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                int aliveNeighbours = countAliveNeighbors(i, j);
                if (board[i][j]) {
                    if (aliveNeighbours == 2 || aliveNeighbours == 3) {
                        newBoard[i][j] = true;
                    } else {
                        newBoard[i][j] = false;
                    }
                } else {
                    if (aliveNeighbours == 3) {
                        newBoard[i][j] = true;
                    } else {
                        newBoard[i][j] = false;
                    }
                }
            }
        }
        board = newBoard;
    }


    private int countAliveNeighbors(int row, int col) {
        int aliveNeighbours = 0;

        // Petla po sasiadach o (-1, 1, 0)
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) {
                    continue;
                }

                // Obliczanie wspolrzednych sasiada dzialajace dla tych na brzegach
                int neighborRow = (row + i + rows) % rows;
                int neighborCol = (col + j + cols) % cols;

                // Liczenie zywych sasiadow (true)
                if (board[neighborRow][neighborCol]) {
                    aliveNeighbours++;
                }
            }
        }

        return aliveNeighbours;
    }
}