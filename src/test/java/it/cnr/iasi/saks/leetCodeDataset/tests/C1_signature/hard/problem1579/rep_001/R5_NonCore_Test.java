package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R5_NonCore_Test {

    @Test
    public void testHappyPath() {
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

    @Test
    public void testOnlyType3Edges() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {3, 2, 0},
            {3, 0, 3},
            {3, 1, 3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(2, result);
    }

    @Test
    public void testType1AndType2Edges() {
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
    public void testDisconnectedAlice() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1, 0, 1},
            {2, 1, 2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testDisconnectedBob() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {2, 0, 1},
            {1, 1, 2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testMixedEdgesWithRedundancy() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {1, 0, 2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testSingleNode() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testTwoNodesOneType3Edge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 0, 1}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testTwoNodesTwoType3Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 0, 1},
            {3, 0, 1}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testNotFullyConnectedForBoth() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {1, 0, 1},
            {2, 2, 3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }
}
