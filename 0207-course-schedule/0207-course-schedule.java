class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        //build graph 
         
        ArrayList<ArrayList<Integer>>adj = new ArrayList<>();
     
        for(int i = 0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

        int indeg[] = new int[numCourses];

        for(int p[]: prerequisites){
            adj.get(p[1]).add(p[0]);

            indeg[p[0]]++;
        }

        Queue<Integer>q = new LinkedList<>();

        for(int i = 0 ;i<indeg.length;i++){
            if(indeg[i]==0){
                q.add(i);
            }
        } 

        int count = 0;
        while(!q.isEmpty()){
            int curr = q.remove();
            
            count++;

            for(int neigh: adj.get(curr)){
                indeg[neigh]--;

                if(indeg[neigh]==0) {
                    q.add(neigh);
                }
            }
        }
       return count == numCourses;
    }
}