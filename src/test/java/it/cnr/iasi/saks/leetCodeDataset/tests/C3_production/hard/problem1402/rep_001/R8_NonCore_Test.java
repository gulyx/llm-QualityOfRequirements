package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R8_NonCore_Test {

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {3, 1, 2};
        assertEquals(14, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSomeNegatives() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, 1, 4};
        assertEquals(9, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAllNegatives() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, -2, -1};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSinglePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        assertEquals(5, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSingleNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAddNegativeWithPositiveSum() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 3};
        assertEquals(5, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAddNegativeWithZeroSum() {
        Solution subject = new Solution();
        int[] satisfaction = {-2, 3};
        assertEquals(4, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testMiddleSubsetOptimal() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, 1, 2, 3};
        assertEquals(15, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testDiscardNegativeAfterPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {-4, -3, 2};
        assertEquals(2, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testMultipleSteps() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 2, 5};
        assertEquals(18, subject.maxSatisfaction(satisfaction));
    }
}
