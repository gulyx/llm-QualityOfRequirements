package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R2_NonCore_Test {

    @Test
    void testSingleNodeNoEdges() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testSingleNodeWithRedundantEdge() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {{3, 1, 1}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testMinimalHappyPath() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testMultipleEdgesSameConnectivity() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
                {3, 1, 2},
                {3, 2, 3},
                {3, 1, 3}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testDisconnectedGraphForBob() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
                {3, 1, 2},
                {1, 2, 3}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testFullyConnectedWithMixedEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
                {3, 1, 2},
                {2, 2, 3}
        };
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testRedundantType3Edge() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
                {3, 1, 2},
                {3, 1, 3},
                {3, 2, 3}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testSeparateEdgesForAliceAndBob() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
                {1, 1, 2},
                {2, 1, 3},
                {3, 2, 3}
        };
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testInsufficientEdgesForAlice() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
                {3, 1, 2},
                {3, 3, 4}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testMaximumRemovableEdgesInTreeStructure() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
                {3, 1, 2},
                {3, 1, 3},
                {3, 1, 4},
                {3, 2, 3}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }
}
