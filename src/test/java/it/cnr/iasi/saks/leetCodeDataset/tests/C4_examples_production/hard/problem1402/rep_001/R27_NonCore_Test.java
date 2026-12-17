package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R27_NonCore_Test {
    private final Solution subject = new Solution();

    @Test
    public void testExample1() {
        int[] input = {-1, -8, 0, 5, -9};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllPositives() {
        int[] input = {4, 3, 2};
        assertEquals(20, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllNegatives() {
        int[] input = {-1, -4, -5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testMultiplePositives() {
        int[] input = {1, 2, 3, 4};
        assertEquals(30, subject.maxSatisfaction(input));
    }

    @Test
    public void testSinglePositive() {
        int[] input = {5};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    public void testSingleNegative() {
        int[] input = {-5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllZeros() {
        int[] input = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeNegative() {
        int[] input = {-1, 3, 3};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    public void testOptimalSubset() {
        int[] input = {-5, 1, 5};
        assertEquals(12, subject.maxSatisfaction(input));
    }

    @Test
    public void testZerosWithPositive() {
        int[] input = {0, 0, 5};
        assertEquals(15, subject.maxSatisfaction(input));
    }
}
