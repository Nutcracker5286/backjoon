import java.util.*;
import java.io.*;

class Main {
    static int w, h;
    static char[][] board;
    static int[][] dist;
    static int[] dx = {1, 0, -1, 0};
    static int[] dy = {0, 1, 0, -1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine().trim());

        w = Integer.parseInt(st.nextToken());
        h = Integer.parseInt(st.nextToken());

        board = new char[h][w];
        dist = new int[h][w];

        // 'C' 두 개의 좌표를 담을 리스트
        List<int[]> cPos = new ArrayList<>();

        for (int i = 0; i < h; i++) {
            board[i] = br.readLine().trim().toCharArray();
            Arrays.fill(dist[i], -1); // 방문하지 않은 곳은 -1로 초기화
            for (int j = 0; j < w; j++) {
                if (board[i][j] == 'C') {
                    cPos.add(new int[]{i, j});
                }
            }
        }

        Queue<int[]> q = new ArrayDeque<>();
        int[] start = cPos.get(0);
        int[] end = cPos.get(1);

        q.offer(start);
        dist[start[0]][start[1]] = 0;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int cx = cur[0];
            int cy = cur[1];

            for (int dir = 0; dir < 4; dir++) {
                int nx = cx + dx[dir];
                int ny = cy + dy[dir];

                // 범위를 벗어나거나 벽('*')을 만날 때까지 한 방향으로 끝까지 직진
                while (nx >= 0 && nx < h && ny >= 0 && ny < w && board[nx][ny] != '*') {
                    // 아직 한 번도 방문하지 않은 칸만 거리 갱신 후 큐에 삽입
                    if (dist[nx][ny] == -1) {
                        dist[nx][ny] = dist[cx][cy] + 1;
                        q.offer(new int[]{nx, ny});
                    }
                    // 이미 방문한 칸이라도 벽이 아니므로 통과해서 계속 전진!
                    nx += dx[dir];
                    ny += dy[dir];
                }
            }
        }

        // 첫 직선 발사는 거울이 필요 없으므로 직선 이동 횟수에서 1을 뺌
        System.out.println(dist[end[0]][end[1]] - 1);
    }
}
