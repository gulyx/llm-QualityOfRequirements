package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R27_NonCore_Test {

    @Test
    void testMinimalCase() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testTwoType3EdgesSameNodes() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}, {3, 0, 1}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testType1And2Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 0, 1}, {2, 0, 1}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testTriangleType3Edges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {3, 0, 2}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testSingleNode() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {{3, 0, 0}, {3, 0, 0}};
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testAliceOnlyEdge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 0, 1}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testBobOnlyEdge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{2, 0, 1}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testRedundantType1Edge() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {1, 0, 2}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testRedundantType2Edge() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {2, 0, 2}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testBobDisconnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {1, 0, 2}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }
}
