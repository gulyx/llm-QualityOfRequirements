package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1579.rep_001;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;

public class Original_Test {

    @Test
    public void testExample1() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3,1,2},
            {3,2,3},
            {1,1,3},
            {1,2,4},
            {1,1,2},
            {2,3,4}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(2, result);
    }

    @Test
    public void testExample2() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3,1,2},
            {3,2,3},
            {1,1,4},
            {2,1,4}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(0, result);
    }

    @Test
    public void testExample3() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3,2,3},
            {1,1,2},
            {2,3,4}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(-1, result);
    }

    @Test
    public void testSingleNode() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(0, result);
    }

    @Test
    public void testTwoNodesOneType3Edge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3,1,2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(0, result);
    }

    @Test
    public void testOnlyType1AndType2Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1,1,2}, {2,1,2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(0, result);
    }

    @Test
    public void testCycleInType3Edges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3,1,2},
            {3,2,3},
            {3,1,3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(1, result);
    }

    @Test
    public void testAliceConnectedBobNot() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1,1,2}, {1,1,2}}; // Two type 1 edges
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(-1, result);
    }

    @Test
    public void testBobConnectedAliceNot() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{2,1,2}, {2,1,2}}; // Two type 2 edges
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(-1, result);
    }

    @Test
    public void testRedundantEdgesForBoth() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3,1,2},
            {3,1,3},
            {3,2,3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(1, result);
    }
}
