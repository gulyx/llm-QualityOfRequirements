package it.cnr.iasi.saks.leetCodeDataset.tests.C2_examples.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

public class R27_NonCore_Test {

    @Test
    public void testEmptyString() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions(""), "Empty string should require 0 insertions");
    }

    @Test
    public void testSingleCharacter() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("a"), "Single character string should require 0 insertions");
    }

    @Test
    public void testTwoSameCharacters() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aa"), "Two same characters should require 0 insertions");
    }

    @Test
    public void testTwoDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("ab"), "Two different characters should require 1 insertion");
    }

    @Test
    public void testThreeDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"), "Three different characters should require 2 insertions");
    }

    @Test
    public void testEvenLengthPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("abba"), "Even-length palindrome should require 0 insertions");
    }

    @Test
    public void testGivenExampleZzazz() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("zzazz"), "Example 'zzazz' should require 0 insertions");
    }

    @Test
    public void testGivenExampleMbadm() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("mbadm"), "Example 'mbadm' should require 2 insertions");
    }

    @Test
    public void testGivenExampleLeetcode() {
        Solution subject = new Solution();
        assertEquals(5, subject.minInsertions("leetcode"), "Example 'leetcode' should require 5 insertions");
    }

    @Test
    public void testMultipleInsertionsRequired() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"), "String 'abcd' should require 3 insertions");
    }
}
