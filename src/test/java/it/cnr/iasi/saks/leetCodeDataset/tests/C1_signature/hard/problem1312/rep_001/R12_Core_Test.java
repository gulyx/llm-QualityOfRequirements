package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

public class R12_Core_Test {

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
    public void testEvenLengthNonPalindrome() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"));
    }

    @Test
    public void testOddLengthNonPalindrome() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    public void testCbbd() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("cbbd"));
    }

    @Test
    public void testAbac() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("abac"));
    }
}
