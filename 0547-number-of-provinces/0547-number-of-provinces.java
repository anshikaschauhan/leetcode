class Solution {

    public static void dfs(int[][] isConnected, boolean[] visited, int index){
        visited[index] = true;
        for(int i =0; i<isConnected.length; i++){
            if(isConnected[index][i]== 1 && !visited[i]){
                dfs(isConnected, visited, i);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
       int V = isConnected.length;
       boolean[] visited = new boolean[V];
       int count =0;

       for(int i = 0; i<V; i++){
        if(!visited[i]){
            count++;
            dfs(isConnected,visited,i);
        }
       } 
       return count;
    }
}