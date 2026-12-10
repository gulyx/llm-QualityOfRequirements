package it.cnr.iasi.saks.leetCodeDataset.tests.C2_examples.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

public class R9_NonCore_Test {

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
    public void testAlreadyPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("zzazz"));
    }

    @Test
    public void testExampleMbadm() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("mbadm"));
    }

    @Test
    public void testExampleLeetcode() {
        Solution subject = new Solution();
        assertEquals(5, subject.minInsertions("leetcode"));
    }

    @Test
    public void testAllDifferentCharactersShort() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    public void testAllDifferentCharactersLonger() {
        Solution subject = new Solution();
        assertEquals(4, subject.minInsertions("abcde"));
    }

    @Test
    public void testPartialPalindromeAbca() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("abca"));
    }
}
