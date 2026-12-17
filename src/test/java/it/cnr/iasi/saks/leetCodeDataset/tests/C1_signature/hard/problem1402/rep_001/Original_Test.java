package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Original_Test {

    @Test
    public void testAllPositiveValues() {
        Solution subject = new Solution();
        int[] satisfaction = {5, 4, 3};
        assertEquals(26, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAllNegativeValues() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -4, -3};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testMixedValues() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, -2, 3};
        assertEquals(5, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAllZeros() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSinglePositiveDish() {
        Solution subject = new Solution();
        int[] satisfaction = {3};
        assertEquals(3, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testTwoDishesTakeBoth() {
        Solution subject = new Solution();
        int[] satisfaction = {2, 5};
        assertEquals(12, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testTwoDishesTakeOne() {
        Solution subject = new Solution();
        int[] satisfaction = {5, 2};
        assertEquals(12, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testIncludingZero() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, 0, 5};
        assertEquals(12, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSubsetOfPositives() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, 1, 1, 1};
        assertEquals(6, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSingleNegativeDish() {
        Solution subject = new Solution();
        int[] satisfaction = {-1};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }
}
