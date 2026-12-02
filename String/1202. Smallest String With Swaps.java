class Solution {
    private int[] parent;

    private int find(int x){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    private void union(int a, int b){
        parent[find(a)] = find(b);
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];

        for(int i=0; i<n; i++){
            parent[i] = i;
        }

        for(List<Integer> p: pairs){
            union(p.get(0), p.get(1));
        }

        Map<Integer, PriorityQueue<Character>> groups = new HashMap<>();
        for(int i=0; i<n; i++){
            int root = find(i);
            groups.computeIfAbsent(root, k -> new PriorityQueue<>()).add(s.charAt(i));
        }

        StringBuilder sb = new StringBuilder();
        for(int i=0; i<n; i++){
            sb.append(groups.get(find(i)).poll() );
        }

        return sb.toString();
    }
}