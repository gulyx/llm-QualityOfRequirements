package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R35_NonCore_Test {

    @Test
    void testHappyPath() {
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
    void testOnlyType1AndType2() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {1, 0, 1},
            {2, 0, 1}
        };
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testRedundantType1() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 0, 2},
            {1, 1, 2}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testAliceDisconnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {2, 0, 1},
            {2, 1, 2}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testBobDisconnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1, 0, 1},
            {1, 1, 2}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testSingleType3Edge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 0, 1}
        };
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testMultipleType3WithRedundantEdges() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {3, 2, 3},
            {1, 0, 2},
            {2, 1, 3}
        };
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testRedundantType2() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {2, 0, 1}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testDisconnectedForBoth() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1, 0, 1},
            {2, 1, 2}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testMultipleComponents() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 0, 1},
            {3, 2, 3},
            {1, 0, 2},
            {2, 1, 3}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }
}
