package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R8_NonCore_Test {
    private final Solution subject = new Solution();

    @Test
    void testExample1() {
        int[] input = new int[]{-1, -8, 0, 5, -9};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    void testExample2() {
        int[] input = new int[]{4, 3, 2};
        assertEquals(20, subject.maxSatisfaction(input));
    }

    @Test
    void testExample3() {
        int[] input = new int[]{-1, -4, -5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testAllPositive() {
        int[] input = new int[]{3, 1, 2};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    void testSinglePositive() {
        int[] input = new int[]{5};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testSingleNegative() {
        int[] input = new int[]{-5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testWithZeroAndPositive() {
        int[] input = new int[]{-3, 0, 5};
        assertEquals(12, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludingNegativeButCumulativePositive() {
        int[] input = new int[]{3, -1, -1};
        assertEquals(6, subject.maxSatisfaction(input));
    }

    @Test
    void testZeroAndPositiveDishes() {
        int[] input = new int[]{0, 5};
        assertEquals(10, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludingNegativeButCumulativeStillPositive() {
        int[] input = new int[]{-2, 3, 3};
        assertEquals(13, subject.maxSatisfaction(input));
    }
}
