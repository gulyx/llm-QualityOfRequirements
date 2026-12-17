package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R40_NonCore_Test {

    @Test
    public void testHappyPathMinimal() {
        Solution s = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}};
        assertEquals(0, s.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSingleNode() {
        Solution s = new Solution();
        int n = 1;
        int[][] edges = {};
        assertEquals(0, s.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testNoEdges() {
        Solution s = new Solution();
        int n = 2;
        int[][] edges = {};
        assertEquals(-1, s.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testRedundantType3Edges() {
        Solution s = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {3, 0, 2}};
        assertEquals(1, s.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMixType3WithOthers() {
        Solution s = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}, {1, 0, 1}, {2, 0, 1}};
        assertEquals(2, s.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testAliceNotConnected() {
        Solution s = new Solution();
        int n = 3;
        int[][] edges = {{1, 0, 1}, {1, 1, 2}};
        assertEquals(-1, s.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testBobNotConnected() {
        Solution s = new Solution();
        int n = 3;
        int[][] edges = {{2, 0, 1}, {2, 1, 2}};
        assertEquals(-1, s.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMixedEdgesRequired() {
        Solution s = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}, {2, 0, 1}};
        assertEquals(1, s.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testNecessaryEdgesForBoth() {
        Solution s = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {1, 0, 2}};
        assertEquals(1, s.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testAllEdgesNecessary() {
        Solution s = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {2, 0, 2}, {1, 1, 2}};
        assertEquals(0, s.maxNumEdgesToRemove(n, edges));
    }
}
