package lv1.동영상_재생기;

import java.util.*;

class Solution {
	static int video_sec, op_start_sec, op_end_sec;
	
    public String solution(String video_len, String pos, String op_start, String op_end, String[] commands) {
        String answer = "";
        
        StringTokenizer st = new StringTokenizer(video_len, ":");
        video_sec = 60 * Integer.parseInt(st.nextToken()) + Integer.parseInt(st.nextToken());
        st = new StringTokenizer(pos, ":");
        int pos_sec = 60 * Integer.parseInt(st.nextToken()) + Integer.parseInt(st.nextToken());
        st = new StringTokenizer(op_start, ":");
        op_start_sec = 60 * Integer.parseInt(st.nextToken()) + Integer.parseInt(st.nextToken());
        st = new StringTokenizer(op_end, ":");
        op_end_sec = 60 * Integer.parseInt(st.nextToken()) + Integer.parseInt(st.nextToken());
        
        // 시작 위치가 오프닝 구간에 있다면 건너뛰기
        pos_sec = skip_op(pos_sec);
        
        // 커맨드 처리
        for(String command : commands) {
        	if(command.equals("next")) {
        		pos_sec += 10;
        	}
        	else {
        		pos_sec -= 10;
        	}
        	// 동영상 범위를 벗어나는 경우 동영상 범위 안으로 규정
        	pos_sec = cut_out_of_bounds(pos_sec);
        	// 커맨드 실행 후 오프닝 구간 건너뛰기
        	pos_sec = skip_op(pos_sec);
        }
        
        StringBuilder sb = new StringBuilder();
        int mm = pos_sec / 60;
        int ss = pos_sec % 60;
        if(mm < 10) sb.append("0");
        sb.append(mm).append(":");
        if(ss < 10) sb.append("0");
        sb.append(ss);
        
        answer = sb.toString();
        
        return answer;
    }
    
    private static int skip_op(int pos_sec) {
    	if(pos_sec >= op_start_sec && pos_sec <= op_end_sec) {
    		pos_sec = op_end_sec;
    	}
    	return pos_sec;
    }
    
    private static int cut_out_of_bounds(int pos_sec) {
    	if(pos_sec < 0) {
    		return 0;
    	}
    	if(pos_sec > video_sec) {
    		return video_sec;
    	}
    	return pos_sec;
    }
}