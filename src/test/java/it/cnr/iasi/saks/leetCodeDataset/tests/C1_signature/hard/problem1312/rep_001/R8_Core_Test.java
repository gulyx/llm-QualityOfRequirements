package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

class R8_Core_Test {

    @Test
    void testEmptyString() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions(""));
    }

    @Test
    void testSingleCharacter() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("a"));
    }

    @Test
    void testTwoDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("ab"));
    }

    @Test
    void testThreeCharacters() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    void testAbca() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("abca"));
    }

    @Test
    void testAbbac() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("abbac"));
    }

    @Test
    void testFourDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"));
    }

    @Test
    void testAlreadyPalindromeRacecar() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("racecar"));
    }

    @Test
    void testAllSameCharacters() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aaaaa"));
    }

    @Test
    void testFiveDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(4, subject.minInsertions("abcde"));
    }
}
