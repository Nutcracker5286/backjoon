import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".

/*

3차원 bfs
{방향, 좌표} =  최소 거울 개수

*/
class Main {

    //상 우 하 좌
    static int [] dx = {-1,0,1,0};
    static int [] dy = {0,1,0,-1};

    static int w,h;
    static char[][] brd;
    static int[][][] vis = new int[110][110][4];
    static final int INF = 0x7f7f7f7f;
    static int [][] ls = new int[2][2]; 
    public static void main(String[] args) throws IOException{
        BufferedReader br =  new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine().trim());

        w = Integer.parseInt(st.nextToken());
        h= Integer.parseInt(st.nextToken());
        brd  = new char[h][];
        for(int i=0; i< h; i++){
            brd[i] = br.readLine().trim().toCharArray();
        }

        int idx =0;
        
        for(int i=0; i<h; i++){
            for(int j=0; j<w; j++){
                if(brd[i][j] == 'C'){
                    ls[idx++] = new int []{i,j};
                }
            }
        }

        for(int i=0; i<110; i++)
            for(int j=0; j<110; j++)
                Arrays.fill(vis[i][j],INF);

        ArrayDeque<int []> q = new ArrayDeque<>();

        for(int d=0; d<4; d++){
             q.offer(new int[]{ls[0][0],ls[0][1],d});
            vis[ls[0][0]][ls[0][1]][d]=0;
        }



        while(!q.isEmpty()){
            int cur [] =  q.poll();

            for(int d=0; d<4; d++){
                int nx = cur[0]+dx[d],ny = cur[1] +dy[d];
                int bd = cur[2];

                //180도면 패스 , 상 우 하 좌 
                if((bd+2)%4 == d) continue;
                if(nx< 0 || ny< 0 || nx>=h || ny>=w) continue;
                if(brd [nx][ny] =='*') continue;
                
                int cost = (bd ==d) ? 0 :1;
                int nm  =  vis[cur[0]][cur[1]][bd] + cost;

                //더 작은 거울로 도착 할때만 갱신
                if(vis[nx][ny][d]<= nm) continue;
                vis[nx][ny][d] = nm;
                if(cost ==0)  q.addFirst(new int[]{nx,ny,d});
                else q.addLast(new int[]{nx,ny,d});
            }
        }

        int ans = INF;
        for(int d=0; d<4; d++){
            ans = Math.min(ans, vis[ls[1][0]][ls[1][1]][d]);
                }
        System.out.println(ans);

    }
}