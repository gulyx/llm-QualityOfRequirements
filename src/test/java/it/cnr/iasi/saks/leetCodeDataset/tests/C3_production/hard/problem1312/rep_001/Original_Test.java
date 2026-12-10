package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

public class Original_Test {

    @Test
    public void testEmptyString() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions(""));
    }

    @Test
    public void testSingleCharacter() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("a"));
    }

    @Test
    public void testTwoSameCharacters() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aa"));
    }

    @Test
    public void testTwoDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("ab"));
    }

    @Test
    public void testEvenLengthPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("abba"));
    }

    @Test
    public void testOddLengthPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("abcba"));
    }

    @Test
    public void testLPS2() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("aab"));
    }

    @Test
    public void testAllDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    public void testLongerString() {
        Solution subject = new Solution();
        assertEquals(4, subject.minInsertions("abcde"));
    }

    @Test
    public void testAbca() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abca"));
    }
}
