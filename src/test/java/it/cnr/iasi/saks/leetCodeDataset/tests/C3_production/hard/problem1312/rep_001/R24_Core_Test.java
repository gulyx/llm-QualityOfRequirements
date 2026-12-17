package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;
import static org.junit.jupiter.api.Assertions.*;

public class R24_Core_Test {

    @Test
    public void testEmptyString() {
        Solution subject = new Solution();
        int result = subject.minInsertions("");
        assertEquals(0, result);
    }

    @Test
    public void testSingleCharacter() {
        Solution subject = new Solution();
        int result = subject.minInsertions("a");
        assertEquals(0, result);
    }

    @Test
    public void testTwoSameCharacters() {
        Solution subject = new Solution();
        int result = subject.minInsertions("aa");
        assertEquals(0, result);
    }

    @Test
    public void testTwoDifferentCharacters() {
        Solution subject = new Solution();
        int result = subject.minInsertions("ab");
        assertEquals(1, result);
    }

    @Test
    public void testAlreadyPalindrome() {
        Solution subject = new Solution();
        int result = subject.minInsertions("abba");
        assertEquals(0, result);
    }

    @Test
    public void testThreeDifferentCharacters() {
        Solution subject = new Solution();
        int result = subject.minInsertions("abc");
        assertEquals(2, result);
    }

    @Test
    public void testFourDifferentCharacters() {
        Solution subject = new Solution();
        int result = subject.minInsertions("abcd");
        assertEquals(3, result);
    }

    @Test
    public void testComplexCaseAacecaaa() {
        Solution subject = new Solution();
        int result = subject.minInsertions("aacecaaa");
        assertEquals(1, result);
    }

    @Test
    public void testAcbc() {
        Solution subject = new Solution();
        int result = subject.minInsertions("acbc");
        assertEquals(2, result);
    }

    @Test
    public void testFiveDifferentCharacters() {
        Solution subject = new Solution();
        int result = subject.minInsertions("abcde");
        assertEquals(4, result);
    }
}
