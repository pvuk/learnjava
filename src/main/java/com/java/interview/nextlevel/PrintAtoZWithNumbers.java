package com.java.interview.nextlevel;

import java.util.stream.IntStream;

/**
 * @author PULIPATI VENKATA UDAYKIRAN
 * @since Monday 23-November-2026 12:05:12
 */
public class PrintAtoZWithNumbers {
	public static void main(String[] args) {
		// Print A to Z with 1 to 26 and related ASCII values
		IntStream.rangeClosed('A', 'Z').forEach(c -> System.out.println((c - 'A'+1 ) +"-> "+ (char) c +"-> "+ (int) c));
	}
}
