package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

public class R7And33_NonCore_Test {

    private Solution createInstance() {
        return new Solution();
    }

    @Test
    public void testEmptyString() {
        Solution subject = createInstance();
        assertEquals(0, subject.minInsertions(""));
    }

    @Test
    public void testSingleCharacter() {
        Solution subject = createInstance();
        assertEquals(0, subject.minInsertions("a"));
    }

    @Test
    public void testTwoSameCharacters() {
        Solution subject = createInstance();
        assertEquals(0, subject.minInsertions("aa"));
    }

    @Test
    public void testTwoDifferentCharacters() {
        Solution subject = createInstance();
        assertEquals(1, subject.minInsertions("ab"));
    }

    @Test
    public void testThreeSameCharacters() {
        Solution subject = createInstance();
        assertEquals(0, subject.minInsertions("aaa"));
    }

    @Test
    public void testThreeDifferentCharacters() {
        Solution subject = createInstance();
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    public void testEvenLengthPalindrome() {
        Solution subject = createInstance();
        assertEquals(0, subject.minInsertions("abba"));
    }

    @Test
    public void testEvenLengthNonPalindrome() {
        Solution subject = createInstance();
        assertEquals(3, subject.minInsertions("abcd"));
    }

    @Test
    public void testLongNonPalindrome() {
        Solution subject = createInstance();
        assertEquals(4, subject.minInsertions("abcde"));
    }

    @Test
    public void testMiddleLPS() {
        Solution subject = createInstance();
        assertEquals(1, subject.minInsertions("abac"));
    }
}
