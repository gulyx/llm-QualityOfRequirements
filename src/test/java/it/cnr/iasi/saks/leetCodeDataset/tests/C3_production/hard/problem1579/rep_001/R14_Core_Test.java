package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import static org.junit.jupiter.api.Assertions.*;

public class R14_Core_Test {

    @Test
    public void testHappyPathWithRedundantType3() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3,1,2},
            {3,2,3},
            {3,1,3},
            {3,3,4}
        };
        int expected = 1;
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }

    @Test
    public void testAliceDisconnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1,1,2},
            {2,1,3}
        };
        int expected = -1;
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }

    @Test
    public void testSingleNodeNoEdges() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        int expected = 0;
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }

    @Test
    public void testInsufficientEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3,1,2}
        };
        int expected = -1;
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }

    @Test
    public void testRedundantType3AndType1Type2() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3,1,2},
            {3,2,3},
            {1,1,3},
            {2,1,3}
        };
        int expected = 2;
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }

    @Test
    public void testRedundantType1WithType3() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3,1,2},
            {1,1,2}
        };
        int expected = 1;
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }

    @Test
    public void testBobDisconnected() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {1,1,2}
        };
        int expected = -1;
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }

    @Test
    public void testMixType1Type2AndType3() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3,1,2},
            {1,2,3},
            {2,1,3}
        };
        int expected = 0;
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }

    @Test
    public void testMultipleRedundantEdges() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3,1,2},
            {3,1,3},
            {3,1,4},
            {1,2,3},
            {2,3,4}
        };
        int expected = 2;
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }

    @Test
    public void testSeparateConnectionsRequired() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3,1,2},
            {3,3,4},
            {1,1,3},
            {2,2,4}
        };
        int expected = 0;
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }
}
