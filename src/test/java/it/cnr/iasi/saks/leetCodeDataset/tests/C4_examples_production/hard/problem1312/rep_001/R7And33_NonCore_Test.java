package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R7And33_NonCore_Test {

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
    public void testThreeDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    public void testAlreadyPalindromeLonger() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("racecar"));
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
    public void testAllDifferentCharactersLonger() {
        Solution subject = new Solution();
        assertEquals(4, subject.minInsertions("abcde"));
    }

    @Test
    public void testMiddlePalindromeWithExtensions() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abcbe"));
    }
}
