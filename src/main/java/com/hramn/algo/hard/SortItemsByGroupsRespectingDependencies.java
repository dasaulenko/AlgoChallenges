package com.hramn.algo.hard;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * <strong>1203. Sort Items by Groups Respecting Dependencies</strong>
 *
 * <p>
 * <strong>Difficulty:</strong> Hard
 * <br>
 * <strong>LeetCode:</strong> <a href=
 * "https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/">
 * 1203. Sort Items by Groups Respecting Dependencies</a>
 * <br>
 * <strong>Topic:</strong> double topological sort, Kahn's Algorithm, directed
 * graph, queue
 *
 * <hr>
 *
 * <p>
 * There are {@code n} items each belonging to zero or one of {@code m} groups
 * where {@code group[i]} is the group that the {@code i}-th item belongs to and
 * it's equal to {@code -1} if the {@code i}-th item belongs to no group. The
 * items and the groups are zero indexed. A group can have no item belonging to
 * it.
 *
 * <p>
 * Return a sorted list of the items such that:
 * <ul>
 * <li>The items that belong to the same group are next to each other in the
 * sorted list.</li>
 * <li>There are some relations between these items where {@code beforeItems[i]}
 * is a list containing all the items that should come before the {@code i}-th
 * item in the sorted array (to the left of the {@code i}-th item).</li>
 * </ul>
 * <p>
 * Return any solution if there is more than one solution and return an empty
 * list if there is no solution.
 *
 * <p>
 * <strong>Example 1:</strong>
 * <p>
 * Input: {@code n = 8}, {@code m = 2}, {@code group = [-1,-1,1,0,0,1,0,-1]},
 * {@code beforeItems = [[],[6],[5],[6],[3,6],[],[],[]]}
 * <p>
 * Output: {@code [6,3,4,1,5,2,0,7]}
 *
 * <p>
 * <strong>Example 2:</strong>
 * <p>
 * Input: {@code n = 8}, {@code m = 2}, {@code group = [-1,-1,1,0,0,1,0,-1]},
 * {@code beforeItems = [[],[6],[5],[6],[3],[],[4],[]]}
 * <p>
 * Output: {@code []}
 * <p>
 * Explanation: This is the same as example 1 except that 4 needs to be before 6
 * in the sorted list.
 *
 * <p>
 * <strong>Constraints:</strong>
 * <ul>
 * <li>{@code 1 <= m <= n <= 3 * 10^4}</li>
 * <li>{@code group.length == beforeItems.length == n}</li>
 * <li>{@code -1 <= group[i] <= m - 1}</li>
 * <li>{@code 0 <= beforeItems[i].length <= n - 1}</li>
 * <li>{@code 0 <= beforeItems[i][j] <= n - 1}</li>
 * <li>{@code i != beforeItems[i][j]}</li>
 * <li>{@code beforeItems[i]} does not contain duplicates elements.</li>
 * </ul>
 */
public class SortItemsByGroupsRespectingDependencies {
	private SortItemsByGroupsRespectingDependencies() {
		/* This utility class should not be instantiated */
	}

	/**
	 * Time: O(N + M + E)
	 * Space: O(N + M + E)
	 * where N = n, M = m, E = sum(beforeItems.get(i).size())
	 */
	static class Solution {
		public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
			// Assign individual groups to ungrouped items.
			for (int i = 0; i < n; i++) {
				if (group[i] == -1) {
					group[i] = m++;
				}
			}

			List<List<Integer>> itemGraph = createGraph(n);
			List<List<Integer>> groupGraph = createGraph(m);

			int[] itemIndegree = new int[n];
			int[] groupIndegree = new int[m];

			// Build item and group dependency graphs.
			for (int curr = 0; curr < n; curr++) {
				for (int prev : beforeItems.get(curr)) {

					itemGraph.get(prev).add(curr);
					itemIndegree[curr]++;

					int prevGroup = group[prev];
					int currGroup = group[curr];

					if (prevGroup != currGroup) {
						groupGraph.get(prevGroup).add(currGroup);
						groupIndegree[currGroup]++;
					}
				}
			}

			int[] itemOrder = topologicalSort(
					itemGraph, itemIndegree);

			int[] groupOrder = topologicalSort(
					groupGraph, groupIndegree);

			if (itemOrder.length != n || groupOrder.length != m) {
				return new int[0];
			}

			// Group items while preserving their topological order.
			List<List<Integer>> groupedItems = createGraph(m);

			for (int item : itemOrder) {
				groupedItems.get(group[item]).add(item);
			}

			// Combine groups in topological order.
			int[] result = new int[n];
			int index = 0;

			for (int g : groupOrder) {
				for (int item : groupedItems.get(g)) {
					result[index++] = item;
				}
			}

			return result;
		}

		private List<List<Integer>> createGraph(int size) {
			List<List<Integer>> graph = new ArrayList<>(size);

			for (int i = 0; i < size; i++) {
				graph.add(new ArrayList<>());
			}

			return graph;
		}

		private int[] topologicalSort(List<List<Integer>> graph, int[] indegree) {
			int n = graph.size();
			Deque<Integer> queue = new ArrayDeque<>();

			for (int i = 0; i < n; i++) {
				if (indegree[i] == 0) {
					queue.offer(i);
				}
			}

			int[] order = new int[n];
			int index = 0;

			while (!queue.isEmpty()) {
				int curr = queue.poll();

				order[index++] = curr;

				for (int next : graph.get(curr)) {
					if (--indegree[next] == 0) {
						queue.offer(next);
					}
				}
			}

			return index == n ? order : new int[0];
		}
	}
}
