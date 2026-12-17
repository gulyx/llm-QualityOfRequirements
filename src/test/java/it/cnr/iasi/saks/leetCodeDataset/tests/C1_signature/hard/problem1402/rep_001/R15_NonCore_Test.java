package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R15_NonCore_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {3, 1, 2};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -3, -2};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludeSomeNegatives() {
        Solution subject = new Solution();
        int[] input = {-3, 1, 2};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludeOneNegative() {
        Solution subject = new Solution();
        int[] input = {-1, 5};
        assertEquals(9, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludeSuffix() {
        Solution subject = new Solution();
        int[] input = {-5, -3, 1, 2};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeOnlyPositive() {
        Solution subject = new Solution();
        int[] input = {-5, -2, 3};
        assertEquals(3, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeAllButNegatives() {
        Solution subject = new Solution();
        int[] input = {-4, 1, 2};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeOnePositive() {
        Solution subject = new Solution();
        int[] input = {-10, 1};
        assertEquals(1, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeAllThree() {
        Solution subject = new Solution();
        int[] input = {-1, -1, 5};
        assertEquals(12, subject.maxSatisfaction(input));
    }

    @Test
    void testAllZero() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(input));
    }
}
