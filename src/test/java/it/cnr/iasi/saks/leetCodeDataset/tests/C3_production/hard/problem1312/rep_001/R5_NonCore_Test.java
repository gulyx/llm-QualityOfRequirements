package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R5_NonCore_Test {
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
        int result = subject.minInsertions("madam");
        assertEquals(0, result);
    }

    @Test
    public void testAllDifferentCharacters() {
        Solution subject = new Solution();
        int result = subject.minInsertions("abcd");
        assertEquals(3, result);
    }

    @Test
    public void testPartialPalindrome() {
        Solution subject = new Solution();
        int result = subject.minInsertions("abcb");
        assertEquals(1, result);
    }

    @Test
    public void testThreeDifferentCharacters() {
        Solution subject = new Solution();
        int result = subject.minInsertions("abc");
        assertEquals(2, result);
    }

    @Test
    public void testLongerStringWithSymmetry() {
        Solution subject = new Solution();
        int result = subject.minInsertions("abcde");
        assertEquals(4, result);
    }

    @Test
    public void testComplexPalindromeCase() {
        Solution subject = new Solution();
        int result = subject.minInsertions("aacecaaa");
        assertEquals(2, result);
    }
}
