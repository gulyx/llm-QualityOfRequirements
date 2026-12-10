package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class R38_Core_Test {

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
    void testAllSameCharacters() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aaaaa"), "All same characters should require 0 insertions");
    }

    @Test
    void testFourDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"), "Four different characters should require 3 insertions");
    }

    @Test
    void testFirstLastSame() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("abca"), "String with first and last same character should require 1 insertion");
    }

    @Test
    void testAAB() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("aab"), "String 'aab' should require 1 insertion");
    }

    @Test
    void testGeek() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("geek"), "String 'geek' should require 2 insertions");
    }
}
