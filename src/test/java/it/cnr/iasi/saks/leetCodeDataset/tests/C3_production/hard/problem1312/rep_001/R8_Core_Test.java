package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

public class R8_Core_Test {

    private final Solution subject = new Solution();

    @Test
    public void testEmptyString() {
        assertEquals(0, subject.minInsertions(""));
    }

    @Test
    public void testSingleCharacter() {
        assertEquals(0, subject.minInsertions("a"));
    }

    @Test
    public void testTwoDifferentCharacters() {
        assertEquals(1, subject.minInsertions("ab"));
    }

    @Test
    public void testAlreadyPalindromeEvenLength() {
        assertEquals(0, subject.minInsertions("abba"));
    }

    @Test
    public void testAlreadyPalindromeOddLength() {
        assertEquals(0, subject.minInsertions("abcba"));
    }

    @Test
    public void testThreeCharactersWithTwoSame() {
        assertEquals(1, subject.minInsertions("aab"));
    }

    @Test
    public void testThreeDifferentCharacters() {
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    public void testFourCharactersWithOneMismatch() {
        assertEquals(1, subject.minInsertions("abca"));
    }

    @Test
    public void testFourDifferentCharacters() {
        assertEquals(3, subject.minInsertions("abcd"));
    }

    @Test
    public void testFiveDifferentCharacters() {
        assertEquals(4, subject.minInsertions("abcde"));
    }
}
