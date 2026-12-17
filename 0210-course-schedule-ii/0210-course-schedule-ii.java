
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        // Create graph
        for(int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        int indeg[] = new int[numCourses];

        // Build graph
        for(int p[] : prerequisites) {

            adj.get(p[1]).add(p[0]);

            indeg[p[0]]++;
        }

        Queue<Integer> q = new LinkedList<>();

        // Add nodes with indegree 0
        for(int i = 0; i < numCourses; i++) {
            if(indeg[i] == 0) {
                q.add(i);
            }
        }

        int ans[] = new int[numCourses];
        int index = 0;

        while(!q.isEmpty()) {

            int curr = q.remove();

            ans[index++] = curr;

            for(int neigh : adj.get(curr)) {

                indeg[neigh]--;

                if(indeg[neigh] == 0) {
                    q.add(neigh);
                }
            }
        }

        // Check cycle
        if(index != numCourses) {
            return new int[0];
        }

        return ans;
    }
}
