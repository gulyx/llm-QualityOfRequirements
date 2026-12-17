package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import org.junit.Test;
import static org.junit.Assert.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R7And33_Core_Test {

    @Test
    public void testAllPositiveNumbers() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllNegativeNumbers() {
        Solution subject = new Solution();
        int[] input = {-5, -3, -1};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testMixedWithNegativeIncluded() {
        Solution subject = new Solution();
        int[] input = {-1, 2, 3};
        assertEquals(12, subject.maxSatisfaction(input));
    }

    @Test
    public void testSinglePositiveElement() {
        Solution subject = new Solution();
        int[] input = {5};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    public void testSingleNegativeElement() {
        Solution subject = new Solution();
        int[] input = {-5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeSomeNegativesForHigherSum() {
        Solution subject = new Solution();
        int[] input = {-3, 5, 6};
        assertEquals(25, subject.maxSatisfaction(input));
    }

    @Test
    public void testMiddleSubsetOptimal() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 2, 3, -2};
        assertEquals(18, subject.maxSatisfaction(input));
    }

    @Test
    public void testTwoElementsIncludeBoth() {
        Solution subject = new Solution();
        int[] input = {-1, 10};
        assertEquals(19, subject.maxSatisfaction(input));
    }

    @Test
    public void testSubsetWithMiddleNegativeOptimal() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 5};
        assertEquals(12, subject.maxSatisfaction(input));
    }
}
