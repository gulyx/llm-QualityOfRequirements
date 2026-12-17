package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

public class R38_NonCore_Test {

    @Test
    public void testEmptyString() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions(""), "Empty string requires 0 insertions");
    }

    @Test
    public void testSingleCharacter() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("a"), "Single character string requires 0 insertions");
    }

    @Test
    public void testAlreadyPalindrome() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("racecar"), "Palindrome requires 0 insertions");
    }

    @Test
    public void testTwoDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("ab"), "Two different characters require 1 insertion");
    }

    @Test
    public void testThreeDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"), "Three different characters require 2 insertions");
    }

    @Test
    public void testAllDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"), "Four different characters require 3 insertions");
    }

    @Test
    public void testOneInsertionNeeded() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("abca"), "String requiring one insertion");
    }

    @Test
    public void testLongerWithOneInsertion() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("aacecaaa"), "Complex string requiring one insertion");
    }

    @Test
    public void testAabbCase() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("aabb"), "String 'aabb' requires 2 insertions");
    }

    @Test
    public void testAbcdcCase() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abcdc"), "String 'abcdc' requires 2 insertions");
    }
}
