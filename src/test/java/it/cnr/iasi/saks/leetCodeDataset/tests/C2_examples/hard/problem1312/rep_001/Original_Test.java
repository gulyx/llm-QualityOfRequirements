package it.cnr.iasi.saks.leetCodeDataset.tests.C2_examples.hard.problem1312.rep_001; 
// package it.cnr.iasi.saks.llmQualityOfRequirements.tests.hard.problem1312;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1312.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Original_Test {

    @Test
    public void testEmptyString() {
        Solution subj = new Solution();
        assertEquals(0, subj.minInsertions(""));
    }

    @Test
    public void testSingleCharacter() {
        Solution subj = new Solution();
        assertEquals(0, subj.minInsertions("a"));
    }

    @Test
    public void testTwoSameCharacters() {
        Solution subj = new Solution();
        assertEquals(0, subj.minInsertions("aa"));
    }

    @Test
    public void testTwoDifferentCharacters() {
        Solution subj = new Solution();
        assertEquals(1, subj.minInsertions("ab"));
    }

    @Test
    public void testAllUniqueCharacters() {
        Solution subj = new Solution();
        assertEquals(3, subj.minInsertions("abcd"));
    }

    @Test
    public void testFixWithOneInsertion() {
        Solution subj = new Solution();
        assertEquals(1, subj.minInsertions("abca"));
    }

    @Test
    public void testInsertForFirstLastDifferent() {
        Solution subj = new Solution();
        assertEquals(2, subj.minInsertions("abc"));
    }

    @Test
    public void testAlreadyPalindrome() {
        Solution subj = new Solution();
        assertEquals(0, subj.minInsertions("zzazz"));
    }

    @Test
    public void testExampleMbadm() {
        Solution subj = new Solution();
        assertEquals(2, subj.minInsertions("mbadm"));
    }

    @Test
    public void testExampleLeetcode() {
        Solution subj = new Solution();
        assertEquals(5, subj.minInsertions("leetcode"));
    }
}
