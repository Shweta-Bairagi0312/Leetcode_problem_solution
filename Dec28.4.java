public  void dfs(ArrayList<Edge>[]graph, int curr, boolean[]visit){
    System.out.println(curr+"");
    visit[curr] = true;
    for(int i = 0; i<graph[curr].size(); i++){
        Edge e = graph[curr].get(i);
        if(!visit[e.dest]){
            dfs(graph, e.dest, visit);
        }
    }

   
}
