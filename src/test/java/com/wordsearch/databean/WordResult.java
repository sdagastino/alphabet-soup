package com.wordsearch.databean;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class WordResultTest {

    @Test
    @DisplayName("Constructor should initialize word correctly")
    void testConstructor() {
        WordResult result = new WordResult("HELLO");

        assertEquals("HELLO", result.getWord());
        assertNotNull(result.getLetterPositionList());
        assertTrue(result.getLetterPositionList().isEmpty());
    }

    @Test
    @DisplayName("Should allow setting and getting word")
    void testSetAndGetWord() {
        WordResult result = new WordResult("TEST");
        result.setWord("WORLD");

        assertEquals("WORLD", result.getWord());
    }

    @Test
    @DisplayName("addLetterPosition should add letters correctly")
    void testAddLetterPosition() {
        WordResult result = new WordResult("JAVA");

        result.addLetterPosition("J", 0, 0);
        result.addLetterPosition("A", 1, 0);
        result.addLetterPosition("V", 2, 0);
        result.addLetterPosition("A", 3, 0);

        List<LetterPosition> positions = result.getLetterPositionList();
        
        assertEquals(4, positions.size());
        assertEquals("J", positions.get(0).getLetter());
        assertEquals("A", positions.get(1).getLetter());
        assertEquals("V", positions.get(2).getLetter());
        assertEquals("A", positions.get(3).getLetter());
    }

    @Test
    @DisplayName("addLetterPosition should prevent duplicates")
    void testAddLetterPositionPreventsDuplicates() {
        WordResult result = new WordResult("TEST");

        result.addLetterPosition("T", 5, 5);
        result.addLetterPosition("T", 5, 5); // duplicate
        result.addLetterPosition("E", 6, 6);

        assertEquals(2, result.getLetterPositionList().size());
    }

    @Test
    @DisplayName("getLetterPositionList should initialize lazily")
    void testLazyInitialization() {
        WordResult result = new WordResult("LAZY");

        // List should be initialized on first get
        List<LetterPosition> list = result.getLetterPositionList();
        assertNotNull(list);
        assertTrue(list.isEmpty());

        // Adding should work after lazy init
        result.addLetterPosition("X", 10, 20);
        assertEquals(1, list.size());
    }

    @Test
    @DisplayName("setLetterPositionList should replace the list")
    void testSetLetterPositionList() {
        WordResult result = new WordResult("REPLACE");

        List<LetterPosition> newList = List.of(
            new LetterPosition("A", 1, 1),
            new LetterPosition("B", 2, 2)
        );

        result.setLetterPositionList(newList);

        assertEquals(2, result.getLetterPositionList().size());
        assertEquals("A", result.getLetterPositionList().get(0).getLetter());
    }

    @Test
    @DisplayName("Should handle null word")
    void testNullWord() {
        WordResult result = new WordResult(null);
        assertNull(result.getWord());

        result.setWord("NOTNULL");
        assertEquals("NOTNULL", result.getWord());
    }

    @Test
    @DisplayName("Should handle null coordinates in LetterPosition")
    void testNullCoordinates() {
        WordResult result = new WordResult("NULLTEST");

        result.addLetterPosition("N", null, null);
        result.addLetterPosition("U", 1, null);

        assertEquals(2, result.getLetterPositionList().size());
    }
}
