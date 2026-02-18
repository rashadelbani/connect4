package connect4.model;

import model.Field;
import model.Model;
import model.Color;
import model.Player;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ModelTest {

    private Player activePlayer;

    @Test
    public void testGameMode() {
        Model model = new Model();
        model.gameMode(true); // Setze den zweiten Spieler als Computer
        assertTrue(model.getPlayer2().isPc());
    }

    @Test
    public void testNewGame() {
        Model model = new Model();
        model.newGame();
        assertEquals(Color.EMPTY, model.getField().getGameField()[0][0]);

        assertNotNull(model.getPlayer1());
        assertNotNull(model.getPlayer2());
        assertEquals("Draw", model.getWinner().getName());


    }







    @Test
    public void testRun() {

        Model model = new Model();
        model.newGame();
        model.gameMode(true);
        model.move(0);
        assertTrue(model.getActivePlayer().isPc());
    }


    @Test
    public void testChooseColumn() {
        Model model = new Model();
        ArrayList<Integer> freePlaces = model.getFreePlaces();
        model.chooseColumn(freePlaces);
        assertDoesNotThrow(() -> model.chooseColumn(freePlaces));
    }

    @Test
    public void testMove() {
        Model model = new Model();
        Field field = model.getField();
        Player player= new Player("player1");
        player= model.getPlayer1();
        Player player1 = model.getPlayer1();
        Player player2 = model.getPlayer2();
        player1.setActive(true);
        player2.setActive(false);

        // Set up the game field to have a winning condition for player 1
        Color[][] gameField = {
                {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
        };
        gameField[0][0] = player1.getColor();
        gameField[1][0] = player1.getColor();
        gameField[2][0] = player1.getColor();
        gameField[3][0] = player1.getColor();
        field.setGameField(gameField);

        // Call the method and check if the active player is toggled correctly
        model.move(3);
        assertFalse(player2.isActive());


        // Check if the winner is set correctly
        if (field.checkWinConditions(getActivePlayer())) {
            model.getWinner().setName(getActivePlayer().getName());
        }
        assertEquals(player1.getName(), model.getWinner().getName());
    }





    @Test
    public void testGetWinner() {
        Model model = new Model();
        assertNotNull(model.getWinner());
        assertEquals("Draw", model.getWinner().getName());
    }

    @Test
    public void testGetActivePlayer() {
        Model model = new Model();
        model.newGame();
        model.gameMode(false);
        assertEquals(model.getPlayer1(), model.getActivePlayer());


        model.move(3);
        assertEquals(model.getPlayer2(), model.getActivePlayer());

        model.move(4);
        assertEquals(model.getPlayer1(), model.getActivePlayer());

    }


    @Test
    public void testToggleActivePlayer() {
        Model model = new Model();
        Player player1 = model.getPlayer1();
        Player player2 = model.getPlayer2();
        model.toggleActivePlayer();
        assertFalse(player1.isActive());
        assertTrue(player2.isActive());
        model.toggleActivePlayer();
        assertTrue(player1.isActive());
        assertFalse(player2.isActive());
    }

    @Test
    void testGetField() {
        Model model = new Model();
        assertNotNull(model.getField());

    }

    public Player getActivePlayer() {
        return activePlayer;
    }

    public void setActivePlayer(Player activePlayer) {
        this.activePlayer = activePlayer;
    }
}

