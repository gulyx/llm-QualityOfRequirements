package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import static org.junit.jupiter.api.Assertions.*;

public class R3_Core_Test {

    @Test
    public void testHappyPath() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {3, 1, 3}, {3, 2, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testSingleNodeWithEdge() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {{3, 1, 1}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testTwoNodesOneEdge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testTwoNodesTwoEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}, {3, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testThreeNodesInsufficientEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testAliceConnectedBobNot() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {1, 2, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testBobConnectedAliceNot() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {2, 2, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testType1AndType2Edges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{1, 1, 2}, {1, 2, 3}, {2, 1, 2}, {2, 2, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testRedundantType3Edges() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{3, 1, 2}, {3, 1, 3}, {3, 1, 4}, {3, 2, 3}, {3, 2, 4}, {3, 3, 4}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(3, result);
    }

    @Test
    public void testMixedType3AndType2Edges() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{3, 1, 2}, {3, 1, 3}, {3, 1, 4}, {2, 1, 2}, {2, 1, 3}, {2, 1, 4}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(3, result);
    }
}
