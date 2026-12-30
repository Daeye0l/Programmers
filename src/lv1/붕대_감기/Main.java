package lv1.붕대_감기;

public class Main {

	public static void main(String[] args) {
		Solution sol = new Solution();
		int[] bandage = {5, 1, 5};
		int health = 30;
		int[][] attacks = {{2, 10}, {9, 15}, {10, 5}, {11, 5}};
		System.out.println(sol.solution(bandage, health, attacks));
	}
}