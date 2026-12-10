package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R32_NonCore_Test {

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
    public void testAllDifferentCharactersFourLength() {
        Solution subject = new Solution();
        int result = subject.minInsertions("abcd");
        assertEquals(3, result);
    }

    @Test
    public void testExample1_zzazz() {
        Solution subject = new Solution();
        int result = subject.minInsertions("zzazz");
        assertEquals(0, result);
    }

    @Test
    public void testExample2_mbadm() {
        Solution subject = new Solution();
        int result = subject.minInsertions("mbadm");
        assertEquals(2, result);
    }

    @Test
    public void testExample3_leetcode() {
        Solution subject = new Solution();
        int result = subject.minInsertions("leetcode");
        assertEquals(5, result);
    }

    @Test
    public void testStringAbcda() {
        Solution subject = new Solution();
        int result = subject.minInsertions("abcda");
        assertEquals(2, result);
    }

    @Test
    public void testPalindromeAbba() {
        Solution subject = new Solution();
        int result = subject.minInsertions("abba");
        assertEquals(0, result);
    }
}
