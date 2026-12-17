package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R12_NonCore_Test {

    @Test
    void testAllPositiveNumbers() {
        Solution subject = new Solution();
        int[] satisfaction = {1, 2, 3};
        int expected = 14;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testAllNegativeNumbers() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, -1};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSinglePositiveElement() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSingleNegativeElement() {
        Solution subject = new Solution();
        int[] satisfaction = {-5};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testMixedWithBeneficialNegatives() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, -2, 5};
        int expected = 11;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testIncludingZero() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 2, 3};
        int expected = 13;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testTakeLastTwoElements() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, 3, 4};
        int expected = 13;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testTakeOnlyHighestElement() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 1};
        int expected = 1;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testTakeAllElements() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, -2, 4, 5};
        int expected = 25;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testTakeLastElementAndOneMore() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, 1, 5};
        int expected = 12;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }
}
