package com.hramn.algo.medium;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class SmallestStringWithSwapsTest {
	static Stream<Arguments> testCases() {
		return Stream.of(
				Arguments.of( // Example 1
						"dcab",
						List.of(List.of(0, 3), List.of(1, 2)),
						"bacd"),
				Arguments.of( // Example 2
						"dcab",
						List.of(List.of(0, 3), List.of(1, 2), List.of(0, 2)),
						"abcd"),
				Arguments.of( // Example 3
						"cba",
						List.of(List.of(0, 1), List.of(1, 2)),
						"abc"));
	}

	@ParameterizedTest
	@MethodSource("testCases")
	void dfsTreeMapHeapSolution(
			String s,
			List<List<Integer>> pairs,
			String expected) {
		var solution = new SmallestStringWithSwaps.DfsTreeMapHeapSolution();
		assertEquals(expected, solution.smallestStringWithSwaps(s, pairs));
	}

	@ParameterizedTest
	@MethodSource("testCases")
	void bfsSortingSolution(
			String s,
			List<List<Integer>> pairs,
			String expected) {
		var solution = new SmallestStringWithSwaps.BfsSortingSolution();
		assertEquals(expected, solution.smallestStringWithSwaps(s, pairs));
	}

	@ParameterizedTest
	@MethodSource("testCases")
	void dsuHeapSolution(
			String s,
			List<List<Integer>> pairs,
			String expected) {
		var solution = new SmallestStringWithSwaps.DsuHeapSolution();
		assertEquals(expected, solution.smallestStringWithSwaps(s, pairs));
	}

	@ParameterizedTest
	@MethodSource("testCases")
	void dsuArraySolution(
			String s,
			List<List<Integer>> pairs,
			String expected) {
		var solution = new SmallestStringWithSwaps.DsuArraySolution();
		assertEquals(expected, solution.smallestStringWithSwaps(s, pairs));
	}
}
