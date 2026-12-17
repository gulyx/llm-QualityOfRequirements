package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R27_NonCore_Test {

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
    public void testSingleNodeNoEdges() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testTwoNodesTwoType3Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3,1,2},
            {3,1,2}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testTwoNodesType1AndType2Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {1,1,2},
            {2,1,2}
        };
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testType3AndType1SameEdge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3,1,2},
            {1,1,2}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testOnlyType1EdgeDisconnectedForBob() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {1,1,2}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testOnlyType2EdgeDisconnectedForAlice() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {2,1,2}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testThreeNodesOneType3Edge() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3,1,2}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }
}
