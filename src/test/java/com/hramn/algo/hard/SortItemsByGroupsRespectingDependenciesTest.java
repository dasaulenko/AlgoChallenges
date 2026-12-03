package com.hramn.algo.hard;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class SortItemsByGroupsRespectingDependenciesTest {
	static Stream<Arguments> testCases() {
		return Stream.of(
				Arguments.of( // Example 1
						8,
						2,
						new int[] { -1, -1, 1, 0, 0, 1, 0, -1 },
						List.of(List.of(), List.of(6), List.of(5), List.of(6), List.of(3, 6), List.of(), List.of(), List.of()),
						new int[] { 6, 3, 4, 5, 2, 0, 7, 1 }),
				Arguments.of( // Example 2
						8,
						2,
						new int[] { -1, -1, 1, 0, 0, 1, 0, -1 },
						List.of(List.of(), List.of(6), List.of(5), List.of(6), List.of(3), List.of(), List.of(4), List.of()),
						new int[] {}));
	}

	@ParameterizedTest
	@MethodSource("testCases")
	void solution(
			int n,
			int m,
			int[] group,
			List<List<Integer>> beforeItems,
			int[] expected) {
		var solution = new SortItemsByGroupsRespectingDependencies.Solution();
		assertArrayEquals(expected, solution.sortItems(n, m, group, beforeItems));
	}
}
