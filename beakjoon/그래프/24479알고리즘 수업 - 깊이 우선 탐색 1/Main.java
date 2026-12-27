import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static boolean[] visited;
    static int[] search;
    static int count = 0;
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int node = Integer.parseInt(st.nextToken());
        int edge = Integer.parseInt(st.nextToken());
        visited = new boolean[node+1];
        search = new int[node+1];
        int startNode = Integer.parseInt(st.nextToken());
        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0; i<=node; i++) {
            graph.add(new ArrayList<>());
        }

        for(int i=0; i<edge; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            addEdge(graph,u,v);
        }

        graph.forEach(inner -> inner.sort(Comparator.naturalOrder()));
        dfs(graph, startNode);

        for(int i=1; i< search.length; i++) {
            System.out.println(search[i]);
        }
    }
    static void addEdge(List<List<Integer>> graph, int u, int v) {
        graph.get(u).add(v);
        graph.get(v).add(u);
    }

    static void dfs(List<List<Integer>> list, int searchNode) {
        if(visited[searchNode]) return;
        visited[searchNode] = true;
        search[searchNode] = ++count;
        for(int next: list.get(searchNode)) {
            if(!visited[next]) {
                dfs(list,next);
            }
        }
    }
}
