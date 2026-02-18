package connect4.model;

import model.Color;
import model.Field;
import model.Model;
import model.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

public class FieldTest {



        private Field field;
        private Player player1;
        private Player player2;

        @BeforeEach
        public void setup(){

            field = new Field();
            player1 = new Player(Color.RED, false);
            player2 = new Player(Color.BLUE, false);
            field.initializeField();

        }
        @Test
        public void testInitializeField() {
           Field field = new Field();
           field.initializeField();
            for (int i = 0; i < field.getRows(); i++) {
                for (int j = 0; j < field.getColumns(); j++) {
                    assertEquals(Color.EMPTY, field.getGameField()[i][j]);
                    assertNotEquals(Color.BLUE, field.getGameField()[i][j] );
                    assertNotEquals(Color.RED, field.getGameField()[i][j] );
                }

            }
           assertEquals(0, field.getMoves());
        }

    @Test
    public void testPutStone() {
        Field field1 = new Field();
        field1.putStone(1,player1);
        assertEquals(0,field1.getMoves());


    }





    @Test
        void testCheckWinConditions() {
            Model model= new Model();

            field.putStone(0, player1);
            field.putStone(1, player2);
            field.putStone(0, player1);
            field.putStone(1, player2);
            field.putStone(0, player1);
            field.putStone(1, player2);
            field.putStone(0, player1);

            // Überprüfe, ob der Gewinnzustand erkannt wird
            assertTrue(field.checkWinConditions(player1));
            assertFalse(field.checkWinConditions(player2));



        field.putStone(1, player1);
        field.putStone(2, player2);
        field.putStone(1, player1);
        field.putStone(2, player2);
        field.putStone(1, player1);
        field.putStone(2, player2);
        field.putStone(1, player1);

        // Überprüfe, ob der Gewinnzustand erkannt wird
        assertTrue(field.checkWinConditions(player1));
        assertFalse(field.checkWinConditions(player2));

        field.putStone(2, player1);
        field.putStone(3, player2);
        field.putStone(2, player1);
        field.putStone(3, player2);
        field.putStone(2, player1);
        field.putStone(3, player2);
        field.putStone(2, player1);

        // Überprüfe, ob der Gewinnzustand erkannt wird
        assertTrue(field.checkWinConditions(player1));
        assertFalse(field.checkWinConditions(player2));

        field.putStone(3, player1);
        field.putStone(4, player2);
        field.putStone(3, player1);
        field.putStone(4, player2);
        field.putStone(3, player1);
        field.putStone(4, player2);
        field.putStone(3, player1);

        // Überprüfe, ob der Gewinnzustand erkannt wird
        assertTrue(field.checkWinConditions(player1));
        assertTrue(field.checkWinConditions(player2));


        field.putStone(4, player1);
        field.putStone(5, player2);
        field.putStone(4, player1);
        field.putStone(5, player2);
        field.putStone(4, player1);
        field.putStone(5, player2);
        field.putStone(4, player1);

        // Überprüfe, ob der Gewinnzustand erkannt wird
        assertTrue(field.checkWinConditions(player1));
        assertTrue(field.checkWinConditions(player2));


        field.putStone(5, player1);
        field.putStone(6, player2);
        field.putStone(5, player1);
        field.putStone(6, player2);
        field.putStone(5, player1);
        field.putStone(6, player2);
        field.putStone(5, player1);

        // Überprüfe, ob der Gewinnzustand erkannt wird
        assertTrue(field.checkWinConditions(player1));
       // assertFalse(field.checkWinConditions(player2));


        field.putStone(6, player1);
        field.putStone(0, player2);
        field.putStone(6, player1);
        field.putStone(0, player2);
        field.putStone(6, player1);
        field.putStone(0, player2);
        field.putStone(6, player1);

        // Überprüfe, ob der Gewinnzustand erkannt wird
        assertTrue(field.checkWinConditions(player1));
        //assertFalse(field.checkWinConditions(player2));

        model.move(0);
        assertTrue(field.checkWinConditions(player1));



        }

        @Test
        void testWinconDia(){
            Field field = new Field();
            Player player = new Player(Color.RED,false);
            Color[][] gameField = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field.setGameField(gameField);

            assertTrue(field.checkWinConditions(player));


            Field field1 = new Field();
           // Player player = new Player(Color.RED,false);
            Color[][] gameField1 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field1.setGameField(gameField1);

            assertTrue(field1.checkWinConditions(player));


            Field field2 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField2 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field2.setGameField(gameField2);

            assertTrue(field2.checkWinConditions(player));


            Field field3 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField3 = {
                    {Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field3.setGameField(gameField3);

            assertTrue(field3.checkWinConditions(player));

            Field field4 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField4 = {
                    {Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field4.setGameField(gameField4);

            assertTrue(field4.checkWinConditions(player));


            Field field5 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField5 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field5.setGameField(gameField5);

            assertTrue(field5.checkWinConditions(player));


            Field field6 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField6 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field6.setGameField(gameField6);

            assertTrue(field6.checkWinConditions(player));


            Field field7 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField7 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY}
            };
            field7.setGameField(gameField7);

            assertTrue(field7.checkWinConditions(player));



            Field field8 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField8 = {
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field8.setGameField(gameField8);

            assertTrue(field8.checkWinConditions(player));




            Field field9 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField9 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field9.setGameField(gameField9);

            assertTrue(field9.checkWinConditions(player));


            Field field10 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField10 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field10.setGameField(gameField10);

            assertTrue(field10.checkWinConditions(player));



            Field field11 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField11 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY}
            };
            field11.setGameField(gameField11);

            assertTrue(field11.checkWinConditions(player));



            Field field12 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField12 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field12.setGameField(gameField12);

            assertTrue(field12.checkWinConditions(player));

            Field field13 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField13 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field13.setGameField(gameField13);

            assertTrue(field13.checkWinConditions(player));

            Field field14 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField14 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field14.setGameField(gameField14);

            assertTrue(field14.checkWinConditions(player));


            Field field15 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField15 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED}
            };
            field15.setGameField(gameField15);

            assertTrue(field15.checkWinConditions(player));

            ///////////////////////////////////
            Field field16 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField16 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field16.setGameField(gameField16);

            assertTrue(field16.checkWinConditions(player));

            Field field17 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField17 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field17.setGameField(gameField17);

            assertTrue(field17.checkWinConditions(player));

            Field field18 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField18 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field18.setGameField(gameField18);

            assertTrue(field18.checkWinConditions(player));

            Field field19 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField19 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field19.setGameField(gameField19);

            assertTrue(field19.checkWinConditions(player));

            Field field20 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField20 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field20.setGameField(gameField20);

            assertTrue(field20.checkWinConditions(player));

            Field field21 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField21 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field21.setGameField(gameField21);

            assertTrue(field21.checkWinConditions(player));

            Field field22 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField22 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field22.setGameField(gameField22);

            assertTrue(field22.checkWinConditions(player));

            Field field23 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField23 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field23.setGameField(gameField23);

            assertTrue(field23.checkWinConditions(player));

            Field field24 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField24 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field24.setGameField(gameField24);

            assertTrue(field24.checkWinConditions(player));

            Field field25 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField25 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field25.setGameField(gameField25);

            assertTrue(field25.checkWinConditions(player));

            Field field26 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField26 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field26.setGameField(gameField26);

            assertTrue(field26.checkWinConditions(player));

            Field field27 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField27 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field27.setGameField(gameField27);

            assertTrue(field27.checkWinConditions(player));

            Field field28 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField28 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field28.setGameField(gameField28);

            assertTrue(field28.checkWinConditions(player));

            Field field29 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField29 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field29.setGameField(gameField29);

            assertTrue(field29.checkWinConditions(player));

            Field field30 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField30 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field30.setGameField(gameField30);

            assertTrue(field30.checkWinConditions(player));

            Field field31 = new Field();
            // Player player = new Player(Color.RED,false);
            Color[][] gameField31 = {
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.EMPTY, Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY},
                    {Color.RED, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY, Color.EMPTY}
            };
            field31.setGameField(gameField31);

            assertTrue(field31.checkWinConditions(player));



        }



        @Test
        void testIsaAvailableColumn() {
            Field field= new Field();

            for (int i = 0; i < 7; i++) {
                field.putStone(0, player1);
            }

            assertFalse(field.isaAvailableColumn(-1));
            assertFalse(field.isaAvailableColumn(7));


        }

        @Test
        void testIsDraw() {
            assertFalse(field.isDraw());
           // Führe Aktionen durch, um ein Unentschieden zu erreichen
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 6; j++) {
                    field.putStone(i, player1);
                    field.putStone(i, player2);
                }
            }

            assertTrue(field.isDraw());
        }

    @Test
    public void testGetGameField() {
        Field field1= new Field();
        Color[][] gameField = field1.getGameField();
        assertNotNull(gameField);
    }


    @Test
        void getRows() {
            assertEquals(7,field.getRows());
        }

        @Test
        void getColumns() {
           assertEquals(7, field.getColumns());
        }

    @Test
    void testToString() {

        // Überprüfe, ob die Methode ohne Fehler aufgerufen werden kann
        assertNotNull(field.toString());

    }

}

