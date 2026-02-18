/**
 * Das connect4_Modul enthält Field, Color und Player
 * connect4 ist ein strategisches Zwei_Spieler-Spiel, das auf einem viereckigen Spielfeld mit 7 Reihen und 7 Spalten gespielt wird.
 * @since 1.0
 * @author Rasha Delbani
 * @version
 */
package model;

import java.util.ArrayList;
import java.util.Random;

/**
 * Das connect4_Modul enthält Field, Color und Player.
 * Connect4 ist ein strategisches Zwei-Spieler-Spiel, das auf einem viereckigen Spielfeld mit 7 Reihen und 7 Spalten gespielt wird.
 *
 * @since 1.0
 * @author Rasha Delbani
 */
public class Model extends Thread implements IModel {
    private Field field;
    private Player player1;
    private Player player2;
    private Player winner;
    /**
     * Konstruktor für das Model. Initialisiert ein neues Spiel und startet den Thread.
     */
    public Model() {
        newGame();
        start();
    }

    /**
     * setzt den Spielmodus für den zweiten Spieler durch den Parameter pc= true für Computer
     * @param pc gibt an, ob der zweite Spieler ein Computer ist
     */
    public void gameMode(boolean pc) {
        player2 = new Player(Color.BLUE, pc);
    }

    /** startet ein neues Spiel, initialisiert das Spielfeld und Spieler
     * setzt den Gewinner auf "Draw" und gibt das aktuelle Spielfeld auf.
     */
    public void newGame() {
        this.field = new Field();
        field.initializeField();
        player1 = new Player(Color.RED, false);
        player2= new Player(Color.BLUE,true);
        winner = new Player("Draw");
        System.out.println(field);
    }

    /**
     *  Die Hauptmethode, die von der Klasse Thread ausgeführt wird.
     * Simuliert das Denken des Computer_Spielers und wählt eine zufällige Spalte
     */
    @Override
    public void run() {
        try {
            Random random = new Random();
            int thinkingTime = random.nextInt(500,2500);
            Thread.sleep(thinkingTime);
            if (getActivePlayer().isPc()) {
                chooseColumn(getFreePlaces());
            }
            Thread.sleep(500);
            run();

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    /**
     * Gibt eine Liste der freien Spalten zurück
     * @return Liste der freien Spalten.
     */
    public ArrayList<Integer> getFreePlaces() {
        ArrayList<Integer> free = new ArrayList<>();

        for (int i = 0; i < field.getRows(); i++) {
            for (int j = 0; j < field.getColumns(); j++) {
                if (field.getGameField()[i][j] == Color.EMPTY) {
                    free.add(j);
                }
            }
        }
        return free;
    }

    /**
     * Wählt zufällig eine Spalte aus der Liste der freien Spalten und führt einen Spielzug aus.
     *
     * @param freePlaces Liste der freien Spalten.
     */
    public void chooseColumn(ArrayList<Integer> freePlaces) {

        Random random = new Random();
        if (freePlaces.size() > 0) {
            int rand = random.nextInt(0, freePlaces.size());
            move(freePlaces.get(rand));
        }
    }

    /**
     * Führt einen Spielzug in einer bestimmten Spalte aus.
     *
     * @param column Die ausgewählte Spalte für den Spielzug.
     */
    public void move(int column) {

        if (field.isaAvailableColumn(column)) {
            field.putStone(column, getActivePlayer());
            if (!field.checkWinConditions(getActivePlayer())) {
                toggleActivePlayer();
            }
            if (field.checkWinConditions(getActivePlayer())){
                this.winner.setName(getActivePlayer().getName());
            }
        }
    }

    /**
     * Gibt den Gewinner des Spiels zurück.
     *
     * @return Der Gewinner des Spiels.
     */
    public Player getWinner() {
        return winner;
    }

    /**
     * Gibt den aktiven Spieler zurück.
     *
     * @return Der aktive Spieler.
     */
    public Player getActivePlayer() {
        return (player1.isActive()) ? player1 : player2;
    }
    /**
     * Wechselt den aktiven Spieler.
     */
    public void toggleActivePlayer() {
        player1.setActive(!player1.isActive());
        player2.setActive(!player2.isActive());
    }
    /**
     * Gibt das Spielfeld zurück.
     *
     * @return Das Spielfeld.
     */
    public Field getField() {
        return field;
    }

    /**
     * Gibt Spieler 1 zurück.
     *
     * @return Spieler 1.
     */
    public Player getPlayer1() {
        return player1;
    }
    /**
     * Gibt Spieler 2 zurück.
     *
     * @return Spieler 2.
     */

    public Player getPlayer2() {
        return player2;
    }
}
