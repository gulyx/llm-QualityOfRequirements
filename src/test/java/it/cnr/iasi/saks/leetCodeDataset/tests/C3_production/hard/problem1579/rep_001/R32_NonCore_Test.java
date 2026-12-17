package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;

public class R32_NonCore_Test {

    @Test
    public void testHappyPath() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {3, 2, 3},
            {3, 1, 3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testDisconnectedAliceAndBob() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1, 1, 2},
            {2, 2, 3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testDisconnectedBobOnly() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {2, 1, 2},
            {1, 2, 3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testSingleType3Edge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 1, 2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testRedundantType3Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 1, 2},
            {3, 1, 2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testType3AndType2Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 1, 2},
            {2, 1, 2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testAliceAndBobSeparateComponents() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1, 1, 2},
            {2, 1, 3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testBobNotConnected() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 1, 2},
            {3, 2, 3},
            {1, 3, 4}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testRedundantForBobOnly() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 1, 2},
            {3, 1, 3},
            {3, 1, 4},
            {2, 2, 3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testMultipleType3AndType1Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 1, 2},
            {1, 1, 2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }
}
