package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R16_NonCore_Test {

    @Test
    public void testAllType3EdgesConnected() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}, {3, 0, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testOnlyType3EdgesNotEnough() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testSingleNodeNoEdges() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testMultipleType3EdgesFullyConnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 0, 2}, {3, 0, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testType1AndType2Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 1, 2}, {2, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testMixedEdgesWithRedundant() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {3, 2, 3}, {1, 1, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testFullyConnectedWithRedundantEdges() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{3, 1, 2}, {3, 2, 3}, {3, 3, 4}, {3, 1, 4}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testType3AndType1Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}, {1, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testType3EdgesNotConnectingAllNodes() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {3, 2, 3}, {3, 1, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testComplexRedundantEdges() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{3, 1, 2}, {3, 2, 3}, {3, 3, 4}, {3, 1, 4}, {1, 1, 4}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }
}
