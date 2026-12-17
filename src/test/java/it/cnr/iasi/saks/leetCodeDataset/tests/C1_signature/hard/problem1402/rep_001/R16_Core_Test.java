package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R16_Core_Test {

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
    public void testSinglePositiveElement() {
        Solution subject = new Solution();
        int[] satisfaction = {42};
        assertEquals(42, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSingleNegativeElement() {
        Solution subject = new Solution();
        int[] satisfaction = {-10};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testMixedWithProfitableNegatives() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, 1, 2, 3};
        assertEquals(15, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testOptimalSubsetExcludesFirstElements() {
        Solution subject = new Solution();
        int[] satisfaction = {-10, 3, 4};
        assertEquals(11, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testOnlyLastElementIsProfitable() {
        Solution subject = new Solution();
        int[] satisfaction = {-4, -3, 2};
        assertEquals(2, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAllZeros() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testMiddleSubsetIsOptimal() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -1, 2, 3};
        assertEquals(12, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAnotherMiddleSubsetIsOptimal() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, -2, 1, 2};
        assertEquals(6, subject.maxSatisfaction(satisfaction));
    }
}
