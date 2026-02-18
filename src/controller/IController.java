package controller;
/**
 * Schnittstelle für den Vier_gewinnt-Controller.
 *
 * Definiert Methoden, die von einem Vier_gewinnt-Controller implementiert werden müssen.
 */
public interface IController {


    /**
     * Aktualisiert den nächsten Frame des Spiels.
     */
    void nextFrame();

    public void userKey(char key); // Warum public

    public void userInput(int column);

}
