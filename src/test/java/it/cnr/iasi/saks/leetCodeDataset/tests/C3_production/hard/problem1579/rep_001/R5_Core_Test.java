package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R5_Core_Test {

    @Test
    public void testHappyPath() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 0, 1},
            {3, 0, 2},
            {3, 0, 3},
            {3, 1, 2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testMinimumEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testRedundantType1Edge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 0, 1},
            {1, 0, 1}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testAliceDisconnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1, 0, 1},
            {1, 0, 2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testBobDisconnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {2, 0, 1},
            {2, 0, 2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testMultipleType3Edges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {2, 0, 2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testSingleNodeNoEdges() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testSingleNodeRedundantEdge() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {{3, 0, 0}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testEdgesForBothButNoRedundancy() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {1, 0, 1},
            {2, 0, 1}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testCycleInType3Edges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {3, 0, 2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }
}
