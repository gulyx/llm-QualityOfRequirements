package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

class R35_NonCore_Test {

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
    public void testOddLengthPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aba"));
    }

    @Test
    public void testEvenLengthPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("abba"));
    }

    @Test
    public void testAllDifferentCharactersThreeLetters() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    public void testABCA() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("abca"));
    }

    @Test
    public void testAACECAAA() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("aacecaaa"));
    }

    @Test
    public void testABCD() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"));
    }
}
