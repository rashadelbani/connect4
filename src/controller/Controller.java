package controller;

import model.Model;
import view.IView;
/**
 * Der Controller steuert die Interaktionen zwischen dem Model und der View.
 * Er reagiert auf Benutzereingaben und aktualisiert den Spielzustand entsprechend.
 */
public class Controller implements IController{
    private Model model;
    private IView view;
    private GameState state = GameState.START;

    /**
     * Setzt das Model-Objekt für diese Klasse.
     * @param model Das Model-Objekt, das gesetzt werden soll.
     */
    public void setModel(Model model) {
        this.model = model;
    }
    /**
     * Setzt das IView-Objekt für diese Klasse.
     *
     * Diese Methode dient dazu, das IView-Objekt dieser Klasse zu setzen. Das IView-Objekt repräsentiert die Benutzeroberfläche
     * oder die Ansichtskomponente, die mit dieser Klasse interagiert.
     *
     * @param view Das IView-Objekt, das dieser Klasse zugewiesen werden soll.
     */

    public void setView(IView view) {

        this.view = view;
    }

    /**
     * Steuert den Ablauf des Spiels durch den Wechsel des Zustands (State).
     * Diese Methode wird aufgerufen, um das nächste Frame des Spiels zu aktualisieren.
     * Je nach aktuellem Zustand (state) werden unterschiedliche Ansichten (view) gezeichnet.
     */
    public void nextFrame() {
        switch (state) {
            case START -> {
                view.drawStart();
            }
            case SINGLE_PLAYER, TWO_PLAYER -> {
                if (model.getField().checkWinConditions(model.getActivePlayer()) || model.getField().isDraw()) {
                    state = GameState.GAME_OVER;
                }
                view.drawBoard(model.getField());
                view.drawPlay(model.getActivePlayer().getName(), model.getActivePlayer().isPc());

            }
            case GAME_OVER -> {
                view.drawBoard(model.getField());
                view.drawGameOver();
                view.drawWinner(model.getWinner().getName());
            }
        }

    }
    /**
     * Behandelt Benutzereingaben basierend auf dem aktuellen Spielzustand.
     *
     * @param key Der gedrückte Tastenwert, der behandelt werden soll.
     */
    public void userKey(char key) {
        switch (state) {
            case START -> {
                if (key == 'j') {
                    model.newGame();
                    model.gameMode(true);
                    state = GameState.SINGLE_PLAYER;
                } else if (key == 'n') {
                    model.newGame();
                    model.gameMode(false);
                    state = GameState.TWO_PLAYER;
                }
            }
            case SINGLE_PLAYER, TWO_PLAYER -> {

                if (key == 'r') {
                    model.newGame();
                    state = GameState.START;
                }
            }
            case GAME_OVER -> {
                if (key == 'r') {
                    state = GameState.START;
                }
            }


        }
    }

    /**
     * Verarbeitet Benutzereingaben für den Spielzug basierend auf dem übergebenen Spaltenindex.
     *
     * @param column Der Index der ausgewählten Spalte für den Spielzug.
     */
    public void userInput(int column) {
        switch (state) {
            case START -> {

            }
            case SINGLE_PLAYER -> {
                if (!model.getActivePlayer().isPc()) {
                    model.move(column);
                }
            }
            case TWO_PLAYER -> {
                model.move(column);

            }
        }
    }

}
