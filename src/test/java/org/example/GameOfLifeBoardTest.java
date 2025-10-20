package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameOfLifeBoardTest {

    private GameOfLifeBoard gameBoard1;
    private GameOfLifeBoard gameBoard2;

    @BeforeEach
    public void setUp() {
        gameBoard1 = new GameOfLifeBoard(5, 5);
        gameBoard2 = new GameOfLifeBoard(5, 5);
    }

    @Test
    public void testConstructorRandomInitialState() {
        // Test, czy dwa wywołania konstruktora generują różne stany początkowe.
        boolean[][] initialState1 = gameBoard1.getBoard();
        boolean[][] initialState2 = gameBoard2.getBoard();
        assertNotEquals(initialState1, initialState2, "Dwa wywołania konstruktora powinny generować różne stany początkowe");
    }

    @Test
    public void testConstructorWithInitialState() {
        // Test konstruktora z ustalonym początkowym stanem
        boolean[][] initialState = {
                {false, true, false},
                {false, true, false},
                {false, true, false}
        };
        GameOfLifeBoard customBoard = new GameOfLifeBoard(initialState, 3, 3);
        boolean[][] boardState = customBoard.getBoard();

        // Sprawdzenie, czy ustalony stan jest zgodny z oczekiwanym
        assertArrayEquals(initialState, boardState, "Ustalony stan powinien być zgodny z oczekiwanym");
    }

    @Test
    public void testDoStepUnderpopulation() {
        // Test komórek umierających z niedostatecznej liczby sąsiadów
        boolean[][] initialState = {
                {false, false, false},
                {false, true, false},
                {false, false, false}
        };
        GameOfLifeBoard board = new GameOfLifeBoard(initialState, 3, 3);
        board.doStep(3, 3);

        assertFalse(board.getBoard()[1][1], "Komórka z jednym sąsiadem powinna umrzeć z samotności)");
    }

    @Test
    public void testDoStepSurvival() {
        // Test komórki przeżywającej z dwoma lub trzema żywymi sąsiadami
        boolean[][] initialState = {
                {false, true, false},
                {true, true, false},
                {false, false, true}
        };
        GameOfLifeBoard board = new GameOfLifeBoard(initialState, 3, 3);
        board.doStep(3, 3);

        assertTrue(board.getBoard()[1][1], "Komórka z dwoma lub trzema sąsiadami powinna przeżyć");
    }

    @Test
    public void testDoStepOverpopulation() {
        // Test komórek umierających z powodu przeludnienia
        boolean[][] initialState = {
                {true, true, true},
                {true, true, true},
                {true, true, true}
        };
        GameOfLifeBoard board = new GameOfLifeBoard(initialState, 3, 3);
        board.doStep(3, 3);

        assertFalse(board.getBoard()[1][1], "Komórka z więcej niż 3 sąsiadami powinna umrzeć z zatłoczenia");
    }

    @Test
    public void testDoStepReproduction() {
        // Test martwej komórki ożywającej przy trzech żywych sąsiadach
        boolean[][] initialState = {
                {false, false, false},
                {true, false, true},
                {false, true, false}
        };
        GameOfLifeBoard board = new GameOfLifeBoard(initialState, 3, 3);
        board.doStep(3, 3);

        assertTrue(board.getBoard()[1][1], "Martwa komórka z dokładnie 3 sąsiadami powinna powrócić do życia");
    }

    @Test
    public void testDoStepEdges() {
        // Test krawędzi planszy
        boolean[][] initialState = {
                {false, true, false},
                {true, true, true},
                {false, true, false}
        };
        GameOfLifeBoard board = new GameOfLifeBoard(initialState, 3, 3);
        board.doStep(3, 3);

        assertFalse(board.getBoard()[0][1], "Komórka na brzegu powinna działać tak jakby 'sąsiadowała' z komórkami po drugiej stronie planszy ");
        assertFalse(board.getBoard()[2][1], "Komórka na brzegu powinna działać tak jakby 'sąsiadowała' z komórkami po drugiej stronie planszy");
    }
}

