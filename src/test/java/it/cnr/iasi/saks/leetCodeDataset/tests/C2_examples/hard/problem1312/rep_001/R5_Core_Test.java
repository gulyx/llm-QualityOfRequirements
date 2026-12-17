package it.cnr.iasi.saks.leetCodeDataset.tests.C2_examples.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R5_Core_Test {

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
    void testTwoSameCharacters() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aa"));
    }

    @Test
    void testTwoDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("ab"));
    }

    @Test
    void testAlreadyPalindromeZzazz() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("zzazz"));
    }

    @Test
    void testMbadmExample() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("mbadm"));
    }

    @Test
    void testLeetcodeExample() {
        Solution subject = new Solution();
        assertEquals(5, subject.minInsertions("leetcode"));
    }

    @Test
    void testAllDifferentThreeCharacters() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    void testAllDifferentFourCharacters() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"));
    }

    @Test
    void testAbca() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("abca"));
    }
}
