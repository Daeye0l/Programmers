package lv1.동영상_재생기;

public class Main {

	public static void main(String[] args) {
		Solution sol = new Solution();
		
		String answer = sol.solution("10:55", "00:05", "00:15", "06:55", new String[] {"prev", "next", "next"});
		System.out.println(answer);
	}
}