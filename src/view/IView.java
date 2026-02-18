package view;

import model.Field;

/**
 * Schnittstelle für die Vier_gewinnt_Ansicht.
 *
 * Definiert Methoden, die von einer Vier_gewinnt_Ansicht implementiert werden müssen.
 */
public interface IView {
    public void drawStart();

    public void drawGameOver() ;

    public void drawWinner(String name);

    public void drawPlay(String name, boolean pc);

    public void drawBoard(Field field);

    public void mousePressed();

    public void keyPressed();

}
