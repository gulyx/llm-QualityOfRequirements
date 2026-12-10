package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

public class R32_NonCore_Test {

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
    void testThreeCharacters() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"));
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
    void testAllSameCharacters() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aaaaa"));
    }

    @Test
    void testAlreadyPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("abcba"));
    }

    @Test
    void testFourCharacters() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"));
    }
}
