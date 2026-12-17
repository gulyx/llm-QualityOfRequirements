package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R13_Core_Test {

    @Test
    public void testHappyPathTwoNodesOneType3Edge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSingleNodeNoEdges() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSingleNodeSelfLoopType3Edge() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {{3, 1, 1}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testTwoNodesTwoType3Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}, {3, 1, 2}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testThreeNodesFullyConnectedWithType3Edges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {3, 2, 3}, {3, 1, 3}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMixedEdgesAliceAndBobConnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {3, 2, 3},
            {1, 1, 3},
            {2, 1, 3}
        };
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testAliceNotConnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {1, 2, 3}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testBobNotConnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {2, 2, 3}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testBothNotConnected() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 1, 2},
            {1, 3, 4}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMultipleRedundantEdges() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 1, 2},
            {3, 2, 3},
            {3, 3, 4},
            {3, 1, 3},
            {1, 1, 2},
            {2, 3, 4}
        };
        assertEquals(3, subject.maxNumEdgesToRemove(n, edges));
    }
}
