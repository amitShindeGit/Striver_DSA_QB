record Pair<F, S>(F first, S second) {};

class Solution {
	private void topoSort(int node, int[] vis, Stack<Integer> st,
	List<List<Pair<Integer, Integer>> > adj) {
		vis[node] = 1;
		
		for (int i = 0; i<adj.get(node).size(); i++) {
			int v = adj.get(node).get(i).first();
			
			if (vis[v] == 0) {
				topoSort(v, vis, st, adj);
			}
		}
		
		st.push(node);
	}
	
	public ArrayList<Integer> shortestPath(int V, int[][] edges) {
		// code here
		
		List<List<Pair<Integer, Integer>> > adj = new ArrayList<>();
		for (int i = 0; i<V; i++) {
			List<Pair<Integer, Integer>> tempPair = new ArrayList<>();
			adj.add(tempPair);
		}
		
		for (int i = 0; i<edges.length; i++) {
			int u = edges[i][0];
			int v = edges[i][1];
			int wt = edges[i][2];
			
			adj.get(u).add(new Pair<>(v, wt));
		}
		
		// Step1: Get topoSort stack
		int[] vis = new int[V];
		Stack<Integer> st = new Stack<>();
		for (int i = 0; i<V; i++) {
			if (vis[i] == 0) {
				topoSort(i, vis, st, adj);
			}
		}
		
		// Step2: Use TopoSort stack to get shortest path
		ArrayList<Integer> dist = new ArrayList<>();
		for (int i = 0; i<V; i++) {
			dist.add((int)1e9); //1e9 is safer than Integer.MAX_VALUE when math operation is involved!!
		}
		
		dist.set(0, 0);
		while (!st.isEmpty()) {
			int node = st.pop();
			
			
			for (int i = 0; i<adj.get(node).size(); i++) {
				int v = adj.get(node).get(i).first();
				int wt = adj.get(node).get(i).second();
				
				if (dist.get(node) + wt < dist.get(v)) {
					dist.set(v, dist.get(node) + wt);
				}
			}
		}
		
		for (int i = 0; i < V; i++) {
			if (dist.get(i) == 1e9) {
				dist.set(i, -1);
			}
		}
		
		return dist;
		
	}
}
