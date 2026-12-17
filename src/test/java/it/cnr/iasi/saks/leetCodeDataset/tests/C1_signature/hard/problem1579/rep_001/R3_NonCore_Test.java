package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1579.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class R3_NonCore_Test {

    @Test
    void testHappyPath() {
        it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution subject = new it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {3, 0, 2}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testSingleType3Edge() {
        it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution subject = new it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testType1AndType2Edges() {
        it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution subject = new it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution();
        int n = 2;
        int[][] edges = {{1, 0, 1}, {2, 0, 1}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testMultipleType3Edges() {
        it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution subject = new it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution();
        int n = 4;
        int[][] edges = {{3, 0, 1}, {3, 0, 2}, {3, 0, 3}, {3, 1, 2}, {3, 2, 3}};
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testAliceNotConnected() {
        it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution subject = new it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution();
        int n = 2;
        int[][] edges = {{1, 0, 1}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testBobNotConnected() {
        it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution subject = new it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution();
        int n = 2;
        int[][] edges = {{2, 0, 1}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testBothNotConnected() {
        it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution subject = new it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution();
        int n = 3;
        int[][] edges = {};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testRedundantEdges() {
        it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution subject = new it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution();
        int n = 4;
        int[][] edges = {
            {3, 0, 1}, {3, 0, 2}, {3, 0, 3}, {1, 1, 2}, {2, 2, 3}
        };
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testType3AndType1() {
        it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution subject = new it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1}, {3, 1, 2}, {1, 0, 2}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testSingleNode() {
        it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution subject = new it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution();
        int n = 1;
        int[][] edges = {};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }
}
