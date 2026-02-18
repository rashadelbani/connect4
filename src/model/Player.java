package model;
/**
 * Die Klasse repräsentiert einen Spieler im Vier-Gewinnt-Spiel.
 */
public class Player {
    private String name;
    private Color color;
    private boolean active;
    private boolean isPc;

    /**
     * Konstruktor für einen Spieler mit Farbe und der Option, ob es sich um einen Computer-Spieler handelt.
     *
     * @param color Die Farbe des Spielers.
     * @param pc    Gibt an, ob der Spieler ein Computer-Spieler ist.
     */

    public Player(Color color, boolean pc) {
        this.color = color;
        this.active = color == Color.RED;
        this.isPc = pc;
        this.name = (color == Color.RED) ? "player RED" : "player BLUE";
    }

    /**
     * Konstruktor für einen Spieler mit einem gegebenen Namen.
     *
     * @param name Der Name des Spielers.
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Gibt den Namen des Spielers zurück.
     *
     * @return Der Name des Spielers.
     */
    public String getName() {
        return name;
    }

    /**
     * Gibt die Farbe des Spielers zurück.
     *
     * @return Die Farbe des Spielers.
     */

    public Color getColor() {
        return color;
    }

    /**
     * Überprüft, ob der Spieler aktiv ist.
     *
     * @return true, wenn der Spieler aktiv ist, sonst false.
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Setzt den aktiven Zustand des Spielers.
     *
     * @param active Der aktive Zustand des Spielers.
     */
    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Überprüft, ob der Spieler ein Computer-Spieler ist.
     *
     * @return true, wenn der Spieler ein Computer-Spieler ist, sonst false.
     */
    public boolean isPc() {
        return isPc;
    }
    /**
     * Setzt den Namen des Spielers.
     *
     * @param name Der neue Name des Spielers.
     */

    public void setName(String name) {
        this.name = name;
    }
}
