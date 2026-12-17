package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class R3_NonCore_Test {
    @Test
    void testEmptyString() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions(""), "Empty string should require 0 insertions");
    }

    @Test
    void testSingleCharacter() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("a"), "Single character string should require 0 insertions");
    }

    @Test
    void testAlreadyPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("racecar"), "Palindrome should require 0 insertions");
    }

    @Test
    void testTwoDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("ab"), "Two different characters should require 1 insertion");
    }

    @Test
    void testThreeDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"), "Three different characters should require 2 insertions");
    }

    @Test
    void testFourDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"), "Four different characters should require 3 insertions");
    }

    @Test
    void testFirstLastSameButInnerNot() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("abca"), "String with matching first/last but non-palindromic middle should require 1 insertion");
    }

    @Test
    void testAlmostPalindrome() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("race"), "String close to palindrome should require 1 insertion");
    }

    @Test
    void testAllSameCharacters() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aaaaa"), "All same characters string should require 0 insertions");
    }

    @Test
    void testAlternatingCharacters() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abab"), "Alternating characters string should require 2 insertions");
    }
}
