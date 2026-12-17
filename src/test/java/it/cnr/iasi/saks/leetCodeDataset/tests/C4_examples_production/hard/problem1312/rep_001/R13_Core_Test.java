package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;
import static org.junit.jupiter.api.Assertions.*;

public class R13_Core_Test {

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
    public void testThreeCharacterPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aba"));
    }

    @Test
    public void testThreeCharacterNonPalindrome() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("abc"));
    }

    @Test
    public void testFourCharacterPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("abba"));
    }

    @Test
    public void testFourCharacterNonPalindrome() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"));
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
}
