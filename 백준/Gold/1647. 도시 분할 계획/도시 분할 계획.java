import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
/*

최소 신장 트리
유지비로 정렬 후  제일 큰거 제외하고 mst 생성 후 합치기
*/
class Main {

    static int [] p ;

    static int  find( int x){
        if(p[x] < 0 ) return x;
        return p[x] = find(p[x]);
    }


    static boolean union(int u, int v){
        u = find(u);
        v = find(v);

        if(u ==v) return false;
        if(p[u] == p[v]) p[u]--;
        if( p[u] > p[v]) {
            int tmp = u;
            u= v;
            v =tmp;
        }
        p[v] = u;
        return true;
    }
    
    public static void main(String[] args) throws Exception {
        BufferedReader  br =  new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =  new StringTokenizer(br.readLine().trim());
        int  n = Integer.parseInt(st.nextToken());
        int  m = Integer.parseInt(st.nextToken());
        int ans =0;
        List<int []> edge = new ArrayList<>();

        p = new int[n+1];
        Arrays.fill(p,-1);

        for(int i=0; i<m; i++){
            st =  new StringTokenizer(br.readLine().trim());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            edge.add(new int[]{a,b, c});
        }

        edge.sort((a,b ) -> {
            return Integer.compare(a[2] ,b[2]);
            
        });

        //mst 형성
        int cnt =0;
        for(int [] e : edge){
            int u = e[0];
            int v = e[1];
            int c= e[2];

            if(!union(u,v))  continue;
            ans +=c;
            cnt++;
            if( cnt ==n-2) break;
        }
        if(n==2){
        System.out.println(0);
        return ;
        }
        System.out.println(ans);
        
    }
}