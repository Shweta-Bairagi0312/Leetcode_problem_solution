public static void bfs(ArrayList<Edge>[]graph){
    Queue<Integer>q = new LinkedList<>();
    boolean[]visit = new boolean[graph.length];
    q.add(0);
    while(!q.isEmpty()){
        int curr = q.remove();
        if(!visit[curr]){
            System.out.println(curr+" ");
            for(int i = 0; i<graph[curr].size(); i++){
                Edge e = greapg[curr].get(i);
                q.add((e.dest));
            }
        }

    }
}
