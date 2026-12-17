package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R12_Core_Test {

    @Test
    public void testAllTypeThreeEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {3, 2, 3},
            {3, 1, 3}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testInsufficientTypeThreeEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {3, 1, 3}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMixedTypeThreeAndTypeOne() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 1, 2},
            {1, 1, 2}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testOnlyTypeOneEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {1, 1, 2}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testOnlyTypeTwoEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {2, 1, 2}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testRedundantTypeThreeEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {3, 2, 3},
            {3, 1, 3}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSingleNodeNoEdges() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSingleNodeWithRedundantEdge() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {
            {3, 1, 1}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMultipleEdgesWithRedundancy() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {1, 2, 3},
            {2, 1, 3}
        };
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMixedTypeEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {1, 2, 3},
            {2, 1, 3}
        };
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }
}
