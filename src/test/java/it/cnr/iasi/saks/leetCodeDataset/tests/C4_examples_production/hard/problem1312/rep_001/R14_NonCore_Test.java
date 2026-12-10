package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R14_NonCore_Test {

    @Test
    void testZzazz() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("zzazz"));
    }

    @Test
    void testMbadm() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("mbadm"));
    }

    @Test
    void testLeetcode() {
        Solution subject = new Solution();
        assertEquals(5, subject.minInsertions("leetcode"));
    }

    @Test
    void testEmptyString() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions(""));
    }

    @Test
    void testSingleCharacter() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("a"));
    }

    @Test
    void testTwoSameCharacters() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aa"));
    }

    @Test
    void testTwoDifferentCharacters() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("ab"));
    }

    @Test
    void testAba() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aba"));
    }

    @Test
    void testAbc() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    void testAbcd() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"));
    }
}
