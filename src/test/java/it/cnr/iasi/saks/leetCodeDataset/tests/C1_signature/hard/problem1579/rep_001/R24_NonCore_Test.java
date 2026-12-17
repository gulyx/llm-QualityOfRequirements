package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R24_NonCore_Test {

    @Test
    public void testRedundantType3Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}, {3, 0, 1}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testNoEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testAliceAndBobEdgesNeeded() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 0, 1}, {2, 0, 1}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSingleNode() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {{3, 0, 0}, {1, 0, 0}};
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testTriangleWithRedundantEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {3, 0, 2}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testRedundantType3AndType1() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}, {1, 0, 1}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testOnlyAliceEdge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 0, 1}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMultipleRedundantType3Edges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {3, 0, 2}, {3, 0, 2}};
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testBobCannotReach() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {1, 1, 2}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMultipleCycles() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {3, 2, 3},
            {3, 3, 0},
            {3, 0, 2}
        };
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }
}
