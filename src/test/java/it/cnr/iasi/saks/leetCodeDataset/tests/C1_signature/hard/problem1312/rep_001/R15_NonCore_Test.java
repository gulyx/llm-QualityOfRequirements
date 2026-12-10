package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

class R15_NonCore_Test {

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
    void testTwoDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("ab"));
    }

    @Test
    void testTwoSameCharacters() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aa"));
    }

    @Test
    void testThreeCharacterPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aba"));
    }

    @Test
    void testThreeCharactersNonPalindrome() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    void testFourCharactersNonPalindrome() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"));
    }

    @Test
    void testAbca() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("abca"));
    }

    @Test
    void testAbbd() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("abbd"));
    }

    @Test
    void testAacecaaa() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("aacecaaa"));
    }
}
