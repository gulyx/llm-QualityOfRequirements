package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class R16_Core_Test {

    @Test
    void testEmptyString() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions(""), "Empty string requires 0 insertions");
    }

    @Test
    void testSingleCharacter() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("a"), "Single character requires 0 insertions");
    }

    @Test
    void testTwoSameCharacters() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aa"), "Two same characters require 0 insertions");
    }

    @Test
    void testTwoDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("ab"), "Two different characters require 1 insertion");
    }

    @Test
    void testOddLengthPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aba"), "Odd-length palindrome requires 0 insertions");
    }

    @Test
    void testEvenLengthPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("abba"), "Even-length palindrome requires 0 insertions");
    }

    @Test
    void testThreeCharacterNonPalindrome() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"), "Three-character non-palindrome requires 2 insertions");
    }

    @Test
    void testFourCharacterNonPalindrome() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"), "Four-character non-palindrome requires 3 insertions");
    }

    @Test
    void testAAB() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("aab"), "String 'aab' requires 1 insertion");
    }

    @Test
    void testAABB() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("aabb"), "String 'aabb' requires 2 insertions");
    }
}
