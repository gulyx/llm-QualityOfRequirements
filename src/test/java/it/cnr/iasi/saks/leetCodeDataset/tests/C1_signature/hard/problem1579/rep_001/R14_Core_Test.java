package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.Test;
import static org.junit.Assert.*;

public class R14_Core_Test {

    @Test
    void testTriangleType3Edges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {3, 0, 2}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testSingleNodeNoEdges() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testTwoNodesOneType3Edge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testTwoNodesTwoType3Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 0, 1},
            {3, 0, 1}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testTwoNodesNoEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testTwoNodesOnlyType1Edge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 0, 1}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testThreeNodesWithMixedEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1, 0, 1},
            {2, 0, 2},
            {3, 1, 2}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testThreeNodesChainOfType3Edges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2}
        };
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testTwoNodesType3AndType1Edge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 0, 1},
            {1, 0, 1}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testTwoNodesOnlyType3Edge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }
}
