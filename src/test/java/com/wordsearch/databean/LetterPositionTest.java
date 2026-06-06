package com.wordsearch.databean;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LetterPositionTest {

    @Test
    @DisplayName("Constructor should initialize all fields correctly")
    void testConstructor() {
        LetterPosition position = new LetterPosition("A", 5, 7);

        assertEquals("A", position.getLetter());
        assertEquals(5, position.getxCoordinate());
        assertEquals(7, position.getyCoordinate());
    }

    @Test
    @DisplayName("Getters should return correct values after construction")
    void testGetters() {
        LetterPosition position = new LetterPosition("Z", 0, 0);

        assertEquals("Z", position.getLetter());
        assertEquals(0, position.getxCoordinate());
        assertEquals(0, position.getyCoordinate());
    }

    @Test
    @DisplayName("Setters should update values correctly")
    void testSetters() {
        LetterPosition position = new LetterPosition("B", 3, 4);

        // Update values
        position.setLetter("X");
        position.setxCoordinate(10);
        position.setyCoordinate(15);

        assertEquals("X", position.getLetter());
        assertEquals(10, position.getxCoordinate());
        assertEquals(15, position.getyCoordinate());
    }

    @Test
    @DisplayName("Should handle null letter value")
    void testNullLetter() {
        LetterPosition position = new LetterPosition(null, 5, 5);
        assertNull(position.getLetter());
    }

    @Test
    @DisplayName("Should handle negative coordinates")
    void testNegativeCoordinates() {
        LetterPosition position = new LetterPosition("C", -1, -5);
        
        assertEquals("C", position.getLetter());
        assertEquals(-1, position.getxCoordinate());
        assertEquals(-5, position.getyCoordinate());
    }
}