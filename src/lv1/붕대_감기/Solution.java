package lv1.붕대_감기;

class Solution {
	static int attack_idx = 0;
	static int curr;
	
    public int solution(int[] bandage, int health, int[][] attacks) {
        int answer = 0;
        
        int t = bandage[0];
        int x = bandage[1];
        int y = bandage[2];
        curr = health;
        int max = health;
        
        int cnt = 0; // 연속 성공 횟수
        for(int time = 0; time <= attacks[attacks.length-1][0]; time++) {
        	cnt++;
        	
        	// 공격을 받은 경우는 연속 성공 횟수 초기화
        	if(do_attack(time, attacks)) {
        		cnt = 0;
        		if(curr <= 0) break;
        	}
        	// 공격을 받지 않은 경우는 계속해서 회복
        	else {
        		curr += x;
        		if(cnt == t) {
        			cnt = 0;
        			curr += y;
        		}
        		if(curr > max) {
        			curr = max;
        		}
        	}
        }
        
        if(curr <= 0) answer = -1;
        else answer = curr;
      
        return answer;
    }
    
    private static boolean do_attack(int time, int[][] attacks) {
    	if(time == attacks[attack_idx][0]) {
    		curr -= attacks[attack_idx][1];
    		attack_idx++;
    		return true;
    	}
    	return false;
    }
}