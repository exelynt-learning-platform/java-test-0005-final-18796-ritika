package com.exelynt;

public class Pattern {

	public static void main(String[] args) {

		int row = 1;

		for (int r = 1; r <= 15; r++) {
			System.out.print(r + " ");

			if (r == row * (row + 1) / 2) {
				System.out.println();
				row++;
			}
		}
	}
}
