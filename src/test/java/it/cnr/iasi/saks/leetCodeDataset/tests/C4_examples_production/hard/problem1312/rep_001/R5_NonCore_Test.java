package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

class R5_NonCore_Test {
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
    public void testTwoDifferentCharacters() {
        assertEquals(1, subject.minInsertions("ab"));
    }

    @Test
    public void testPalindromeLength5() {
        assertEquals(0, subject.minInsertions("abcba"));
    }

    @Test
    public void testAllDifferentCharacters() {
        assertEquals(3, subject.minInsertions("abcd"));
    }

    @Test
    public void testAbca() {
        assertEquals(1, subject.minInsertions("abca"));
    }

    @Test
    public void testAbc() {
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    public void testExampleZzazz() {
        assertEquals(0, subject.minInsertions("zzazz"));
    }

    @Test
    public void testExampleMbadm() {
        assertEquals(2, subject.minInsertions("mbadm"));
    }

    @Test
    public void testExampleLeetcode() {
        assertEquals(5, subject.minInsertions("leetcode"));
    }
}
