package model;

import java.util.ArrayList;

public interface IModel {

    public void gameMode(boolean pc);

    public void newGame();

    public void run();

    public ArrayList<Integer> getFreePlaces();

    public void chooseColumn(ArrayList<Integer> freePlaces);

    public void move(int column);

    public Player getWinner();

    public Player getActivePlayer();

    public void toggleActivePlayer();

    public Field getField();

    public Player getPlayer1();

    public Player getPlayer2();



}
