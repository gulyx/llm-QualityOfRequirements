package it.cnr.iasi.saks.leetCodeDataset.tests.C2_examples.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class R35_Core_Test {

    @Test
    void testEmptyString() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions(""), "Empty string requires 0 insertions");
    }

    @Test
    void testSingleCharacter() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("a"), "Single character is a palindrome");
    }

    @Test
    void testTwoSameCharacters() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aa"), "Two same characters form a palindrome");
    }

    @Test
    void testTwoDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("ab"), "Two different characters require 1 insertion");
    }

    @Test
    void testAllDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"), "Three different characters require 2 insertions");
    }

    @Test
    void testGivenExample1() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("zzazz"), "Input 'zzazz' is already a palindrome");
    }

    @Test
    void testGivenExample2() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("mbadm"), "Input 'mbadm' requires 2 insertions");
    }

    @Test
    void testAlmostPalindrome() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("abca"), "Input 'abca' needs 1 insertion to become a palindrome");
    }

    @Test
    void testLongestPalindromeSubsequence() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"), "Input 'abcd' requires 3 insertions");
    }

    @Test
    void testPartialRepetition() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("aaab"), "Input 'aaab' requires 1 insertion");
    }
}
