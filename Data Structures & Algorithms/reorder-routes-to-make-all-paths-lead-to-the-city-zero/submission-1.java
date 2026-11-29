class Solution {

    public int minReorder(int n, int[][] connections) {

        Map<Integer, List<Integer>> adj = new HashMap<>();
        Set<String> edges = new HashSet<>();

        for (int[] c : connections) {

            adj.putIfAbsent(c[0], new ArrayList<>());
            adj.putIfAbsent(c[1], new ArrayList<>());

            adj.get(c[0]).add(c[1]);
            adj.get(c[1]).add(c[0]);

            edges.add(c[0] + "_" + c[1]);
        }

        boolean[] visited = new boolean[n];

        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        visited[0] = true;

        int reversals = 0;

        while (!stack.isEmpty()) {

            int u = stack.pop();

            for (int v : adj.get(u)) {

                if (!visited[v]) {

                    if (edges.contains(u + "_" + v)) {
                        reversals++;
                    }

                    visited[v] = true;
                    stack.push(v);
                }
            }
        }

        return reversals;
    }
}