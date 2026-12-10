package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

public class R38_NonCore_Test {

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
    public void testZzazzExample() {
        assertEquals(0, subject.minInsertions("zzazz"));
    }

    @Test
    public void testMbadmExample() {
        assertEquals(2, subject.minInsertions("mbadm"));
    }

    @Test
    public void testLeetcodeExample() {
        assertEquals(5, subject.minInsertions("leetcode"));
    }

    @Test
    public void testEvenPalindromeAbba() {
        assertEquals(0, subject.minInsertions("abba"));
    }

    @Test
    public void testOddPalindromeAbcba() {
        assertEquals(0, subject.minInsertions("abcba"));
    }

    @Test
    public void testAab() {
        assertEquals(1, subject.minInsertions("aab"));
    }
}
