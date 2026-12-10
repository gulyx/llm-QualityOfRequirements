package it.cnr.iasi.saks.leetCodeDataset.tests.C2_examples.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

class R16_NonCore_Test {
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
    public void testZzazz() {
        assertEquals(0, subject.minInsertions("zzazz"));
    }

    @Test
    public void testTwoDifferentCharacters() {
        assertEquals(1, subject.minInsertions("ab"));
    }

    @Test
    public void testMbadm() {
        assertEquals(2, subject.minInsertions("mbadm"));
    }

    @Test
    public void testLeetcode() {
        assertEquals(5, subject.minInsertions("leetcode"));
    }

    @Test
    public void testAllDifferentCharacters() {
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    public void testEvenLengthPalindrome() {
        assertEquals(0, subject.minInsertions("abba"));
    }

    @Test
    public void testOddLengthPalindrome() {
        assertEquals(0, subject.minInsertions("abcba"));
    }

    @Test
    public void testNonPalindromeEvenLength() {
        assertEquals(3, subject.minInsertions("abcd"));
    }
}
