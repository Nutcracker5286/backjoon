import java.util.*;

/*
날짜 + 요청 완료 시간 +  처리 시간
완료 - 시작 +1  = 처리 시간

하루 동안 1초당 최대 처리량을 구하기
완료 시간으로 기록됨


입력 2천
24*60*60

완탐 시 시간 초과 

로그 탐색하면서 차분 배열로 기록 하고 
마지막에 복구해서 순회하면서 체크
24*60*60*1000
공간복잡도 터짐

그리디로  종료시간포함 1초 구간 탐색

*/


class Solution {
    static int diff[] = new int [100000];
    public int solution(String[] lines) {
        int answer = 0;
        int n = lines.length;
        int end[] = new int [n+1];
        int st[] = new int[n+1];
        
        for(int i=0; i< n; i++){
            end[i] = toSec(lines[i]);
            st[i] = toSec(lines[i])-sec(lines[i])+1;
            
        }
        
        
        for(int i=0; i< n; i++){
            int left =  end[i];
            int right =  end[i]+ 999; // 시작구간 포함
            int cnt =0;
            for(int j=0; j<n; j++){
                if(right >= st[j] &&  end[j] >= left )
                    cnt++;
            }
            answer = Math.max(answer,cnt);
        }
        
        
        return answer;
    }
    
    int toSec(String arr){
        String tmp[] = arr.split(" ");
        String ti[] = tmp[1].split(":");
        int h =Integer.parseInt(ti[0]);
        int m = Integer.parseInt(ti[1]);
        double s = Double.parseDouble(ti[2]);
        return (int) (h * 3600_000L + m * 60_000L + Math.round(s * 1000.0));    }
    
    int sec(String arr){
        String tmp[] = arr.split(" ");
        double dur = Double.parseDouble(tmp[2].substring(0, tmp[2].length() - 1));
        return (int) Math.round(dur * 1000.0);
    }
}