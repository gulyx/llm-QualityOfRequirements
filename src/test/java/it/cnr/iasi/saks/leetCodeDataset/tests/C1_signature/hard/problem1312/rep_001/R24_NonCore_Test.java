package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

public class R24_NonCore_Test {

    @Test
    public void testEmptyString() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions(""));
    }

    @Test
    public void testSingleCharacter() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("a"));
    }

    @Test
    public void testTwoSameCharacters() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aa"));
    }

    @Test
    public void testTwoDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("ab"));
    }

    @Test
    public void testThreeCharactersNonPalindrome() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    public void testFourDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"));
    }

    @Test
    public void testTwoPairsSameCharacters() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("aabb"));
    }

    @Test
    public void testAlreadyPalindromeOddLength() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("abcba"));
    }

    @Test
    public void testGeeksExample() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("geeks"));
    }

    @Test
    public void testAAB() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("aab"));
    }
}
