package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

public class R3_Core_Test {

    private final Solution subject = new Solution();

    @Test
    public void testEmptyString() {
        assertEquals(0, subject.minInsertions(""));
    }

    @Test
    public void testSingleCharacter() {
        assertEquals(0, subject.minInsertions("a"));
    }

    @Test
    public void testTwoSameCharacters() {
        assertEquals(0, subject.minInsertions("aa"));
    }

    @Test
    public void testTwoDifferentCharacters() {
        assertEquals(1, subject.minInsertions("ab"));
    }

    @Test
    public void testAlreadyPalindromeOddLength() {
        assertEquals(0, subject.minInsertions("zzazz"));
    }

    @Test
    public void testAlreadyPalindromeEvenLength() {
        assertEquals(0, subject.minInsertions("abba"));
    }

    @Test
    public void testAllUniqueCharacters() {
        assertEquals(4, subject.minInsertions("abcde"));
    }

    @Test
    public void testFourCharactersNonPalindrome() {
        assertEquals(3, subject.minInsertions("abcd"));
    }

    @Test
    public void testGivenExample1() {
        assertEquals(2, subject.minInsertions("mbadm"));
    }

    @Test
    public void testGivenExample2() {
        assertEquals(5, subject.minInsertions("leetcode"));
    }
}
