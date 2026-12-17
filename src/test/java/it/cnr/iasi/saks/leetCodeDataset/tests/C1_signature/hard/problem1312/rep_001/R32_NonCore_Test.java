package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class R32_NonCore_Test {

    private final Solution subject = new Solution();

    @Test
    void testEmptyString() {
        assertEquals(0, subject.minInsertions(""));
    }

    @Test
    void testSingleCharacter() {
        assertEquals(0, subject.minInsertions("a"));
    }

    @Test
    void testAlreadyPalindrome() {
        assertEquals(0, subject.minInsertions("racecar"));
    }

    @Test
    void testTwoDifferentChars() {
        assertEquals(1, subject.minInsertions("ab"));
    }

    @Test
    void testThreeCharsNotPalindrome() {
        assertEquals(1, subject.minInsertions("aab"));
    }

    @Test
    void testAllUniqueChars() {
        assertEquals(3, subject.minInsertions("abcd"));
    }

    @Test
    void testLpsTwo() {
        assertEquals(2, subject.minInsertions("cbbd"));
    }

    @Test
    void testThreeUniqueChars() {
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    void testMultipleSameChars() {
        assertEquals(2, subject.minInsertions("aabb"));
    }

    @Test
    void testAnotherCase() {
        assertEquals(2, subject.minInsertions("abcdc"));
    }
}
