package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;

public class R38_NonCore_Test {

    @Test
    public void testEmptyString() {
        Solution subject = new Solution();
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            subject.minInsertions("");
        });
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
    public void testThreeSameCharacters() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aaa"));
    }

    @Test
    public void testAba() {
        Solution subject = new Solution();
        assertEquals(0, subject.minInsertions("aba"));
    }

    @Test
    public void testAbc() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("abc"));
    }

    @Test
    public void testAbba() {
        Solution subject = new Solution();
        assertEquals(1, subject.minInsertions("abba"));
    }

    @Test
    public void testAbcd() {
        Solution subject = new Solution();
        assertEquals(3, subject.minInsertions("abcd"));
    }

    @Test
    public void testAabb() {
        Solution subject = new Solution();
        assertEquals(2, subject.minInsertions("aabb"));
    }
}
