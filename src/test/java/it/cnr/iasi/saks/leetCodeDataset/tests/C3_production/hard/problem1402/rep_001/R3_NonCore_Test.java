package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R3_NonCore_Test {

    @Test
    public void testAllPositiveNumbers() {
        Solution subject = new Solution();
        int[] satisfaction = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAllNegativeNumbers() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, -1};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testMixedWithProfitableNegatives() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, 2, 4};
        assertEquals(13, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSinglePositiveElement() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        assertEquals(5, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSingleNegativeElement() {
        Solution subject = new Solution();
        int[] satisfaction = {-5};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAllZeros() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testTakeOnlyHighest() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, 3};
        assertEquals(3, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testIncludeNegativeWithPositivePrefixSum() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, -1, 3};
        assertEquals(6, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testTakeAllWithNegativeStart() {
        Solution subject = new Solution();
        int[] satisfaction = {-2, 1, 2};
        assertEquals(6, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testWithZeroAndPositives() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 0, 2};
        assertEquals(5, subject.maxSatisfaction(satisfaction));
    }
}
