package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R12_NonCore_Test {

    @Test
    public void testExample1() {
        Solution subject = new Solution();
        int[] input = {-1, -8, 0, 5, -9};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllPositiveValues() {
        Solution subject = new Solution();
        int[] input = {4, 3, 2};
        assertEquals(20, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllNegativeValues() {
        Solution subject = new Solution();
        int[] input = {-1, -4, -5};
        assertEquals(0, subject.maxSatisfaction(input));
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
        int[] input = {-3};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testZerosWithPositive() {
        Solution subject = new Solution();
        int[] input = {0, 0, 5};
        assertEquals(15, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeNegativeWithPositiveSum() {
        Solution subject = new Solution();
        int[] input = {-1, 2, 3};
        assertEquals(12, subject.maxSatisfaction(input));
    }

    @Test
    public void testAnotherNegativeInclusionCase() {
        Solution subject = new Solution();
        int[] input = {-3, 5, 6};
        assertEquals(25, subject.maxSatisfaction(input));
    }

    @Test
    public void testOptimalSubsetSelection() {
        Solution subject = new Solution();
        int[] input = {1, 2, -3};
        assertEquals(5, subject.maxSatisfaction(input));
    }
}
