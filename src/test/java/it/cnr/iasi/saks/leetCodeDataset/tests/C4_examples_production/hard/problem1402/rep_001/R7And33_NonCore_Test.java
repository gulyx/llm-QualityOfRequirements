package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R7And33_NonCore_Test {

    @Test
    public void testDefaultHappyPath() {
        Solution subject = new Solution();
        int[] input = {-1, -8, 0, 5, -9};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {4, 3, 2};
        assertEquals(20, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-1, -4, -5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testZeroWithNegatives() {
        Solution subject = new Solution();
        int[] input = {-5, -1, 0};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testSinglePositive() {
        Solution subject = new Solution();
        int[] input = {-5, 10};
        assertEquals(15, subject.maxSatisfaction(input));
    }

    @Test
    public void testZeroAndPositive() {
        Solution subject = new Solution();
        int[] input = {-1, 1};
        assertEquals(1, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeNegativeWithPositiveSum() {
        Solution subject = new Solution();
        int[] input = {-1, 3, 4};
        assertEquals(17, subject.maxSatisfaction(input));
    }

    @Test
    public void testSubsetWithNegativeAllowed() {
        Solution subject = new Solution();
        int[] input = {-3, 2, 2, 3};
        assertEquals(19, subject.maxSatisfaction(input));
    }

    @Test
    public void testSingleElement() {
        Solution subject = new Solution();
        int[] input = {-2, 1};
        assertEquals(1, subject.maxSatisfaction(input));
    }

    @Test
    public void testThreeElementsWithNegative() {
        Solution subject = new Solution();
        int[] input = {-1, 2, 3};
        assertEquals(12, subject.maxSatisfaction(input));
    }
}
