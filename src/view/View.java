package view;

import controller.Controller;
import model.Field;
import processing.core.PApplet;
import processing.core.PImage;

public class View extends PApplet implements IView{
    private Controller controller;

     private PImage image;
     private PImage image1;

     private PImage image2;

     private PImage image3;

     private char character = 'j';
    private char character1 = 'n';
    private char character2 = 'r';

    /**
     * Setzt den Controller für das Model.
     * Der Controller wird benötigt, um die Benutzerinteraktionen mit dem Model zu verarbeiten.
     *
     * @param controller Der Controller, der dem Model zugeordnet werden soll.
     * @since 1.0
     */
    public void setController(Controller controller) {
        this.controller = controller;
    }
    /**
     * Die Methode "settings" wird überschrieben, um die Einstellungen für das PApplet-Fenster zu konfigurieren.
     * In dieser Implementierung wird die Größe des Fensters auf 1200 Pixel Breite und 700 Pixel Höhe gesetzt.
     */
    @Override
    public void settings() {

        size(1200, 700);
    }

    /**
     *Die Methode "setup" wird überschrieben, um die Anfangskonfiguration des PApplet-Fensters vorzunehmen.
     */
    @Override
    public void setup() {

   // image = loadImage("C:\\Users\\rasha\\Downloads\\connect4\\connect4\\Images\\CMdous.png");
   // image1=loadImage("C:\\Users\\rasha\\Downloads\\connect4\\connect4\\Images\\S.png");
    image2=loadImage("C:\\Users\\rasha\\Downloads\\connect4\\connect4\\Images\\tree.png");
    image1=loadImage("C:\\Users\\rasha\\Downloads\\connect4\\connect4\\Images\\3d4gewinnt.png");
        image3=loadImage("C:\\Users\\rasha\\Downloads\\connect4\\connect4\\Images\\Download.jpg");
    }

    /**
     * Die Methode "draw" wird überschrieben, um den Zeichenprozess im PApplet-Fenster zu steuern.
     * Die "nextFrame"-Methode des Controllers wird aufgerufen, um den nächsten Frame im Programmablauf zu steuern.
     */
    @Override
    public void draw() {


        background(255,255,255);
        image(image3,700,0,500,700);
        controller.nextFrame();

    }
    /**
     * Die Methode "drawStart" wird verwendet, um den Startbildschirm im PApplet-Fenster zu zeichnen.
     * Der Hintergrund wird mit der Farbe Weiß (255) gefüllt, und der Text wird mit einer Größe von 50 Punkten gezeichnet.
     * Es werden Bilder ("image1") an bestimmten Positionen auf dem Fenster platziert, und die Buchstaben "J" und "N" werden ebenfalls gezeichnet.
     * Ein Text wird angezeigt, der den Spieler auffordert, die Tasten "J" oder "N" zu drücken, um gegen den Computer oder einen anderen Spieler zu spielen.
     * Die Information darüber, welche Taste gedrückt werden soll, wird dynamisch aus den Variablen 'character' und 'character1' abgeleitet.
     */
    public void drawStart() {
        fill(255);
        textSize(50);
       // image(image, 200, 200, 350,200);
        //image(image1, 700, 200, 350,200);
        image(image1,0,0,1200,700);
        text("J", 360, 410);
        text("N", 850, 410);

//String upperCaseString = originalString.toUpperCase();
//        text("", 350, 300); // Anstatt text image information
      //  text("press 'j' to play against computer and 'n' for two player", 25, 685);
        if (Character.isUpperCase(character)) {
            text("press" + character + " to play against computer and"+ character1+" for two player", 25, 685);
        }
    }

    public void drawBackGround(){


    }

    /**
     * Die Methode "drawGameOver" wird verwendet, um den Bildschirm anzuzeigen, wenn das Spiel beendet ist.
     * In dieser Implementierung werden verschiedene grafische Elemente wie Text und Bilder verwendet.
     * Der Hintergrund wird mit der Farbe Schwarz (0) gefüllt, und der Text wird mit einer Größe von 50 Punkten gezeichnet.
     * Es wird der Text "Game Over" in der Mitte des Fensters platziert.
     * Ein Bild ("image2") wird an einer bestimmten Position auf dem Fenster platziert.
     * Ein weiterer Text wird angezeigt, der den Spieler auffordert, die Taste 'r' zu drücken, um das Spiel neu zu starten.
     */

    public void drawGameOver() {
        fill(0);
        textSize(50);
        text("Game Over", 800, 150); //

        image(image2,700,0,500,700);
        fill(0);
        textSize(50);
        text("press 'r' to restart", 750, 600);

    }
/**
        * Die Methode "drawWinner" wird verwendet, um den Bildschirm anzuzeigen, wenn es einen Gewinner gibt oder das Spiel unentschieden endet.
            * In dieser Implementierung werden verschiedene grafische Elemente wie Text verwendet.
            * Wenn der übergebene Name "Draw" ist, wird der Text "its Draw" in der Mitte des Fensters angezeigt.
            * Andernfalls wird der Text "[Name] Has won!" angezeigt, wobei "[Name]" durch den übergebenen Namen ersetzt wird.
            *
            * @param name Der Name des Gewinners oder "Draw" für ein Unentschieden.
 */
    public void drawWinner(String name) {
        if (name.equals("Draw")) {
            fill(0);
            textSize(50);
            text("its " + name, 750, 50);
        } else {
            fill(0);
            textSize(50);
            text(name + " " + "Has " + " won!", 750, 50);
        }
    }

    /**
     * Die Methode "drawPlay" wird verwendet, um den Bildschirm während des Spielzugs anzuzeigen.
     * In dieser Implementierung werden verschiedene grafische Elemente wie Text verwendet.
     * Der Text "Spielername ist am Zug" wird in der Mitte des Fensters angezeigt, wobei "Spielername" durch den übergebenen Namen ersetzt wird.
     * Wenn der Spieler ein Computer ist (pc=true), wird der Text "Denkt nach" ebenfalls angezeigt.
     *
     * @param name Der Name des Spielers, der am Zug ist.
     * @param pc Gibt an, ob der Spieler ein Computer ist (true) oder nicht (false).
     */
    public void drawPlay(String name, boolean pc) {
        fill(0);
        textSize(50);
        text(name + "turn", 750, 350);
        if (pc) {
            fill(0);
            textSize(50);
            text("Thinking", 750, 450);
        }
    }

    /**
     * Die Methode "drawBoard" wird verwendet, um das Spielfeld grafisch im PApplet-Fenster zu zeichnen.
     * In dieser Implementierung werden verschiedene grafische Elemente wie Rechtecke und Kreise verwendet, um den Spielfeldstatus darzustellen.
     * Der übergebene Field-Parameter enthält Informationen über den aktuellen Zustand des Spielfelds.
     *
     * @param field Das Spielfeld, das grafisch dargestellt werden soll.
     */
    public void drawBoard(Field field) {
        int squareSize = 100;

        for (int i = 0; i < field.getRows(); i++) {
            for (int j = 0; j < field.getColumns(); j++) {

                switch (field.getGameField()[i][j]) {
                    case EMPTY -> {
                        fill(255);
                        rect(j * squareSize, i * squareSize, squareSize, squareSize);
                        fill(0);
                        textSize(30);
                        //text(i + ", " + j, j * squareSize + 25, i * squareSize + 50);
                    }
                    case RED -> {
                        fill(255, 0, 0);
                       // rect(j * squareSize, i * squareSize, squareSize, squareSize);
                        ellipse(j * squareSize + squareSize/2, i * squareSize + squareSize/2, squareSize, squareSize);
                    }
                    case BLUE -> {
                        fill(0, 0, 255);
                      //  rect(j * squareSize, i * squareSize, squareSize, squareSize);
                        ellipse(j * squareSize + squareSize/2, i * squareSize + squareSize/2, squareSize, squareSize);
                    }
                }

            }
        }
    }

    /**
     * Die Methode "mousePressed" wird aufgerufen, wenn die Maustaste im PApplet-Fenster gedrückt wird.
     * In dieser Implementierung wird überprüft, welche Position auf dem Spielfeld (welches Quadrat) durch den Mausklick ausgewählt wurde.
     * Die Position wird in Zeilen und Spalten umgerechnet und dann die Methode "userInput" des Controllers aufgerufen,
     * um den Benutzerinput zu verarbeiten. Zusätzlich wird die ausgewählte Position auf der Konsole ausgegeben.
     */
    public void mousePressed() {
        int squareSize = 100;
        int row = mouseY / squareSize;
        int column = mouseX / squareSize;

        controller.userInput(column);
        System.out.println("Clicked on row: " + row + ", column: " + column);
    }

    /**
     * Die Methode "keyPressed" wird aufgerufen, wenn eine Taste auf der Tastatur gedrückt wird.
     * In dieser Implementierung wird die Methode "userKey" des Controllers aufgerufen und der gedrückte Tastenwert übergeben
     *@see Controller#userKey(char)
     */
    @Override
    public void keyPressed() {
        controller.userKey(key);
    }

}
