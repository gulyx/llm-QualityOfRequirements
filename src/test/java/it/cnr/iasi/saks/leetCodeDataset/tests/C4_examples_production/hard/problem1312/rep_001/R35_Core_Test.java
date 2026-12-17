package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R35_Core_Test {

    @Test
    void testEmptyString() {
        Solution subject = new Solution();
        int result = subject.minInsertions("");
        assertEquals(0, result);
    }

    @Test
    void testSingleCharacter() {
        Solution subject = new Solution();
        int result = subject.minInsertions("a");
        assertEquals(0, result);
    }

    @Test
    void testTwoSameCharacters() {
        Solution subject = new Solution();
        int result = subject.minInsertions("aa");
        assertEquals(0, result);
    }

    @Test
    void testTwoDifferentCharacters() {
        Solution subject = new Solution();
        int result = subject.minInsertions("ab");
        assertEquals(1, result);
    }

    @Test
    void testEvenLengthPalindrome() {
        Solution subject = new Solution();
        int result = subject.minInsertions("abba");
        assertEquals(0, result);
    }

    @Test
    void testOddLengthPalindrome() {
        Solution subject = new Solution();
        int result = subject.minInsertions("abcba");
        assertEquals(0, result);
    }

    @Test
    void testReverseOfPalindrome() {
        Solution subject = new Solution();
        int result = subject.minInsertions("abc");
        assertEquals(2, result);
    }

    @Test
    void testAllDifferentCharacters() {
        Solution subject = new Solution();
        int result = subject.minInsertions("abcd");
        assertEquals(3, result);
    }

    @Test
    void testExampleZzazz() {
        Solution subject = new Solution();
        int result = subject.minInsertions("zzazz");
        assertEquals(0, result);
    }

    @Test
    void testExampleMbadm() {
        Solution subject = new Solution();
        int result = subject.minInsertions("mbadm");
        assertEquals(2, result);
    }

    @Test
    void testExampleLeetcode() {
        Solution subject = new Solution();
        int result = subject.minInsertions("leetcode");
        assertEquals(5, result);
    }
}
