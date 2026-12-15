class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < V; i++) {
            ans = Math.min(ans, bfs(i, adj));
        }

        return (ans == Integer.MAX_VALUE) ? -1 : ans;
    }

    private int bfs(int start, ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();

        int[] dist = new int[V];
        int[] parent = new int[V];

        Arrays.fill(dist, -1);
        Arrays.fill(parent, -1);

        Queue<Integer> q = new LinkedList<>();

        dist[start] = 0;
        q.add(start);

        int minCycle = Integer.MAX_VALUE;

        while (!q.isEmpty()) {
            int node = q.poll();

            for (int neighbor : adj.get(node)) {

                if (dist[neighbor] == -1) {
                    dist[neighbor] = dist[node] + 1;
                    parent[neighbor] = node;
                    q.add(neighbor);
                }
                else if (parent[node] != neighbor) {
                    minCycle = Math.min(
                        minCycle,
                        dist[node] + dist[neighbor] + 1
                    );
                }
            }
        }

        return minCycle;
    }
}