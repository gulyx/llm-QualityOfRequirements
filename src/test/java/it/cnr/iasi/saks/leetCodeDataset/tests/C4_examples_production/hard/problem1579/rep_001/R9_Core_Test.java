package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1579.rep_001;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;

public class R9_Core_Test {

    @Test
    public void testExample1() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3,1,2},
            {3,2,3},
            {1,1,3},
            {1,2,4},
            {1,1,2},
            {2,3,4}
        };
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testExample2() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3,1,2},
            {3,2,3},
            {1,1,4},
            {2,1,4}
        };
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testExample3() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3,2,3},
            {1,1,2},
            {2,3,4}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testN1WithRedundantEdges() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {
            {3,1,1},
            {3,1,1}
        };
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testN2SingleType3Edge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3,1,2}
        };
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testN2TwoType3Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3,1,2},
            {3,1,2}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMixedTypeEdgesBothNeeded() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {1,1,2},
            {2,1,2}
        };
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testAliceNotConnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1,1,2},
            {1,2,3}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testBobNotConnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {2,1,2},
            {2,2,3}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testCycleWithType3Edges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3,1,2},
            {3,2,3},
            {3,1,3}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }
}
