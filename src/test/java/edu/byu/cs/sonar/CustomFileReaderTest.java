package edu.byu.cs.sonar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CustomFileReaderTest {

    private CustomFileReader sut;

    @BeforeEach
    void setUp() {
        sut = new CustomFileReader("readMe1.txt");
    }

    @Test
    void testHowManyWordsInFile() throws FileNotFoundException {
        assertEquals(4, sut.howManyWordsInFile(), "There should be 4 words in readMe1.txt");
    }

    @Test
    void testReturnThatWord() throws FileNotFoundException {
        assertEquals("I", sut.returnThatWord(1), "The first word should be I in readMe1.txt");
    }

    @Test
    void testFindNewWord() throws FileNotFoundException {
        sut.findNewWord("C");
        assertEquals("Computer ", sut.getNewSentence(), "Computer should be found when C queried");
    }

    @Test
    void testGetNewSentence() {
        assertEquals("", sut.getNewSentence(), "New sentence should be empty initially");
    }

    @Test
    void setNewSentence() {
        String betterSentence = "New Sentence.";
        sut.setNewSentence(betterSentence);
        assertEquals(betterSentence, sut.getNewSentence());
    }

    @Test
    void testMissingFileThrows() {
        CustomFileReader missing = new CustomFileReader("doesNotExist.txt");
        assertThrows(FileNotFoundException.class, missing::howManyWordsInFile);
    }

    @Test
    void testToString() {
        sut.setNewSentence("Hello");
        assertEquals("Hello 0", sut.toString());
    }

    @Test
    void testEqualReadersAreEqual() {
        CustomFileReader other = new CustomFileReader("readMe1.txt");
        assertEquals(sut, other);
        assertEquals(sut.hashCode(), other.hashCode());
    }

    @Test
    void testNotEqualToNullOrOtherType() {
        assertNotEquals(null, sut);
        Object differentType = "readMe1.txt";
        assertNotEquals(differentType, sut);
    }

    @Test
    void testDifferentPathNotEqual() {
        assertNotEquals(new CustomFileReader("readMe2.txt"), sut);
    }

    @Test
    void testDifferentSentenceNotEqual() {
        CustomFileReader other = new CustomFileReader("readMe1.txt");
        other.setNewSentence("Different");
        assertNotEquals(other, sut);
    }

    @Test
    void testDifferentCountNotEqual() throws FileNotFoundException {
        CustomFileReader other = new CustomFileReader("readMe1.txt");
        other.howManyWordsInFile();
        assertNotEquals(other, sut);
    }
}
