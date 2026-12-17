package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R13_NonCore_Test {

    @Test
    void testRedundantType3Edges() {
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
    void testSingleNodeAllEdgesRemovable() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {
            {3, 0, 0},
            {3, 0, 0}
        };
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testTwoNodesOneEdge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testOnlyAliceEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 0, 1}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testOnlyBobEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{2, 0, 1}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testTwoType3EdgesBetweenSameNodes() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 0, 1},
            {3, 0, 1}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testType3AndRedundantType1() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {1, 0, 2}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testType3Type1Type2ButNoRedundancy() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {1, 0, 2},
            {2, 1, 2}
        };
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testFourNodesRedundantType3Edges() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {3, 2, 3},
            {3, 0, 3}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testMultipleRedundantEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 0, 1},
            {1, 0, 1},
            {2, 0, 1}
        };
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }
}
