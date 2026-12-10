package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

public class R12_NonCore_Test {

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
    public void testAlreadyPalindrome() {
        assertEquals(0, subject.minInsertions("abba"));
    }

    @Test
    public void testThreeCharacters() {
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    public void testFourCharacters() {
        assertEquals(3, subject.minInsertions("abcd"));
    }

    @Test
    public void testAbca() {
        assertEquals(1, subject.minInsertions("abca"));
    }

    @Test
    public void testRace() {
        assertEquals(3, subject.minInsertions("race"));
    }

    @Test
    public void testFiveCharacters() {
        assertEquals(4, subject.minInsertions("abcde"));
    }
}
