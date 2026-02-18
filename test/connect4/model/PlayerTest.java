package connect4.model;

import model.Color;
import model.Player;


import static org.junit.Assert.*;

public class PlayerTest {


        @org.junit.jupiter.api.Test
        public void testConstructorWithColorAndPc() {
                Color color = Color.RED;
                boolean isPc = true;
                Player player = new Player(color, isPc);
                assertEquals(color, player.getColor());
                assertTrue(player.isActive());
                assertEquals(isPc, player.isPc());
                assertEquals("player RED", player.getName());
        }

        @org.junit.jupiter.api.Test
        public void testConstructorWithName() {
                String name = "TestPlayer";
                Player player = new Player(name);
                assertEquals(name, player.getName());
        }



       @org.junit.jupiter.api.Test
        void testGetName() {
                String name = "TestPlayer";
                Player player = new Player(name);
                assertEquals(name, player.getName());
        }

        @org.junit.jupiter.api.Test
        void testGetColor() {
                Color color = Color.BLUE;
                Player player = new Player(color, false);
                assertEquals(color, player.getColor());
        }

        @org.junit.jupiter.api.Test
        void testIsActive() {

                Player player = new Player(Color.RED, false);
                assertTrue(player.isActive());
                player.setActive(false);
                assertFalse(player.isActive());
        }

        @org.junit.jupiter.api.Test
        void testSetActive() {
                Player player = new Player(Color.RED, true);
                assertTrue(player.isActive());
                player.setActive(false);
                assertFalse(player.isActive());
                player.setActive(true);
                assertTrue(player.isActive());


        }

        @org.junit.jupiter.api.Test
        void testIsPc() {

                boolean isPc = true;
                Player player = new Player(Color.RED, isPc);
                assertEquals(isPc, player.isPc());
        }

        @org.junit.jupiter.api.Test
        void testSetName() {

                String name = "NewName";
                Player player = new Player("OldName");
                player.setName(name);
                assertEquals(name, player.getName());
        }
    }

