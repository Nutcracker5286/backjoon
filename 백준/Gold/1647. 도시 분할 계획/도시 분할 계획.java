import java.util.*;
import java.io.*;

class Main {
    static class Node implements Comparable<Node> {
        int to, cost;

        Node(int to, int cost) {
            this.to = to;
            this.cost = cost;
        }

        @Override
        public int compareTo(Node o) {
            return Integer.compare(this.cost, o.cost);
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine().trim());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        if (n == 2) {
            System.out.println(0);
            return;
        }

        List<Node>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine().trim());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            adj[a].add(new Node(b, c));
            adj[b].add(new Node(a, c));
        }

        boolean[] visited = new boolean[n + 1];
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.offer(new Node(1, 0)); // 1번 정점에서 시작

        int ans = 0;
        int maxEdge = 0;
        int cnt = 0;

        while (!pq.isEmpty()) {
            Node cur = pq.poll();

            if (visited[cur.to]) continue;
            visited[cur.to] = true;

            ans += cur.cost;
            maxEdge = Math.max(maxEdge, cur.cost);
            cnt++;

            if (cnt == n) break; // 모든 정점(n개) 연결 완료 시 종료

            for (Node next : adj[cur.to]) {
                if (!visited[next.to]) {
                    pq.offer(next);
                }
            }
        }

        // 전체 MST 비용에서 가장 큰 간선 1개 비용 제거
        System.out.println(ans - maxEdge);
    }
}
