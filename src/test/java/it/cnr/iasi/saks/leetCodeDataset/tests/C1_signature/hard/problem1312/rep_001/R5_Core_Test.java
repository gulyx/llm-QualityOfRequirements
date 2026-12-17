package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class R5_Core_Test {

    private final Solution subject = new Solution();

    @Test
    void testEmptyString() {
        assertEquals(0, subject.minInsertions(""), "Empty string requires 0 insertions");
    }

    @Test
    void testSingleCharacter() {
        assertEquals(0, subject.minInsertions("a"), "Single character is already a palindrome");
    }

    @Test
    void testEvenLengthPalindrome() {
        assertEquals(0, subject.minInsertions("abba"), "Even-length palindrome requires 0 insertions");
    }

    @Test
    void testOddLengthPalindrome() {
        assertEquals(0, subject.minInsertions("racecar"), "Odd-length palindrome requires 0 insertions");
    }

    @Test
    void testTwoDifferentCharacters() {
        assertEquals(1, subject.minInsertions("ab"), "Two different characters require 1 insertion");
    }

    @Test
    void testThreeDifferentCharacters() {
        assertEquals(2, subject.minInsertions("abc"), "Three different characters require 2 insertions");
    }

    @Test
    void testAabc() {
        assertEquals(2, subject.minInsertions("aabc"), "String with overlapping palindromic subsequence");
    }

    @Test
    void testAbca() {
        assertEquals(1, subject.minInsertions("abca"), "String with matching first and last character");
    }

    @Test
    void testAllSameCharacters() {
        assertEquals(0, subject.minInsertions("aaaa"), "All same characters form a palindrome");
    }

    @Test
    void testAllUniqueCharacters() {
        assertEquals(4, subject.minInsertions("abcde"), "All unique characters in 5-length string");
    }
}
