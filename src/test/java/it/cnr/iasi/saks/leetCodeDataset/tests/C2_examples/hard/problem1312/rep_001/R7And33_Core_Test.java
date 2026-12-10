package it.cnr.iasi.saks.leetCodeDataset.tests.C2_examples.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

public class R7And33_Core_Test {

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
    public void testAllSameCharacters() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aaaa"));
    }

    @Test
    public void testEvenLengthPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("abba"));
    }

    @Test
    public void testTwoDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("ab"));
    }

    @Test
    public void testAllUniqueEvenLength() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"));
    }

    @Test
    public void testExampleOne() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("zzazz"));
    }

    @Test
    public void testExampleTwo() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("mbadm"));
    }

    @Test
    public void testExampleThree() {
        Solution subject = new Solution();
        assertEquals(5, subject.minInsertions("leetcode"));
    }

    @Test
    public void testAbca() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("abca"));
    }
}
