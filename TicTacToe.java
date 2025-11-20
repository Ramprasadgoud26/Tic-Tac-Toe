package com.games;

import java.util.Scanner;

public class TicTacToe {

	static char[][] arr = { { ' ', ' ', ' ' }, { ' ', ' ', ' ' }, { ' ', ' ', ' ' } };

	static char curr = 'X';

	static void board() {
		for (int i = 0; i < arr.length; i++) {
			System.out.println("-------------");
			for (int j = 0; j < arr.length; j++) {
				System.out.print("| " + arr[i][j] +" ");

			}
			System.out.println();

		}
		System.out.println("-------------");
	}

	static boolean isValid(int r, int c) {

		if (r < 0 || r > 2 || c < 0 || c > 2 || arr[r][c] != ' ') {
			return false;
		}
		return true;
	}

	static boolean isWinner() {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (arr[0][i] == curr && arr[1][i] == curr && arr[2][i] == curr) {
					return true;
				}
				if (arr[i][0] == curr && arr[i][1] == curr && arr[i][2] == curr) {
					return true;
				}
				if ((arr[0][0] == curr && arr[1][1] == curr && arr[2][2] == curr)
						|| arr[0][2] == curr && arr[1][1] == curr && arr[2][0] == curr) {
						return true;
				}
			}
		}
		return false;
	}

	static boolean isDraw() {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (arr[i][j] == ' ') {
					return false;
				}
			}
		}

		return true;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		while (true) {
			board();
			System.out.println(curr+"-->Choice");
			System.out.println("Enter a Row:");
			int r = sc.nextInt();
			System.out.println("Enter a Column:");
			int c = sc.nextInt();
			if (isValid(r, c)) {
				arr[r][c] = curr;
				if (isWinner()) {
					board();
					System.out.println(curr + "--> is Winner!!");
					break;
				}

				if (isDraw()) {
					board();
					System.out.println("The Game is Draw!!");
					break;
				}
				curr = curr == 'X' ? 'O' : 'X';
			} else {
				System.out.println("Invalid Position...Try Again!!");
			}

		}
		sc.close();
	}

}
