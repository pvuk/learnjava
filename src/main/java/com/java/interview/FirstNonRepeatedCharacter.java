package com.java.interview;

import java.util.Arrays;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Company: Bristlecone
 * 
 * @author PULIPATI VENKATA UDAYKIRAN
 * @since Wednesday 30-December-2026 10:13:18
 */
public class FirstNonRepeatedCharacter {
	public static void main(String[] args) {
		String input = "swiss";//first non repeating character
		Entry<String, Long> entry = Arrays.asList(input.split("")).
				stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
				.filter(set -> set.getValue() == 1).findFirst().orElse(null);
		System.out.println("First Non Repeating Character: " + entry.getKey());
	}
}
