package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R35_Core_Test {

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
    void testEvenLengthPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("abba"));
    }

    @Test
    void testOddLengthPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("abcba"));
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
    void testFourUniqueCharacters() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"));
    }

    @Test
    void testAAB() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("aab"));
    }

    @Test
    void testGeek() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("geek"));
    }

    @Test
    void testAacecaaa() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("aacecaaa"));
    }
}
