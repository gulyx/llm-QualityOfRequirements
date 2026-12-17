package it.cnr.iasi.saks.leetCodeDataset.tests.C2_examples.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

class R14_NonCore_Test {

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
    void testExistingPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("zzazz"));
    }

    @Test
    void testExampleMBADM() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("mbadm"));
    }

    @Test
    void testABC() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    void testABCD() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"));
    }

    @Test
    void testLeetcode() {
        Solution subject = new Solution();
        assertEquals(5, subject.minInsertions("leetcode"));
    }

    @Test
    void testAACECAAA() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("aacecaaa"));
    }
}
