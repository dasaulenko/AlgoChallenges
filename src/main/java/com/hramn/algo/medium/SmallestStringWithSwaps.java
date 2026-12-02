package com.hramn.algo.medium;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;

/**
 * <strong>1202. Smallest String With Swaps</strong>
 *
 * <p>
 * <strong>Difficulty:</strong> Medium
 * <br>
 * <strong>LeetCode:</strong>
 * <a href="https://leetcode.com/problems/smallest-string-with-swaps/">
 * 1202. Smallest String With Swaps</a>
 * <br>
 * <strong>Topic:</strong> array, hash table, string, dfs, dsu, sorting, graph,
 * heap
 *
 * <hr>
 *
 * <p>
 * You are given a string {@code s}, and an array of pairs of indices in the
 * string {@code pairs} where {@code pairs[i] = [a, b]} indicates 2
 * indices(0-indexed) of the string.
 *
 * <p>
 * You can swap the characters at any pair of indices in the given {@code pairs}
 * any number of times.
 *
 * <p>
 * Return the lexicographically smallest string that {@code s} can be changed to
 * after using the swaps.
 *
 * <p>
 * <strong>Example 1:</strong>
 * <p>
 * Input: {@code s = "dcab"}, {@code pairs = [[0,3],[1,2]]}
 * <p>
 * Output: {@code "bacd"}
 * <p>
 * Explaination:
 * <br>
 * Swap {@code s[0]} and {@code s[3]}, {@code s = "bcad"}
 * <br>
 * Swap {@code s[1]} and {@code s[2]}, {@code s = "bacd"}
 *
 * <p>
 * <strong>Example 2:</strong>
 * <p>
 * Input: {@code s = "dcab"}, {@code pairs = [[0,3],[1,2],[0,2]]}
 * <p>
 * Output: {@code "abcd"}
 * <p>
 * Explaination:
 * <br>
 * Swap {@code s[0]} and {@code s[3]}, {@code s = "bcad"}
 * <br>
 * Swap {@code s[0]} and {@code s[2]}, {@code s = "acbd"}
 * <br>
 * Swap {@code s[1]} and {@code s[2]}, {@code s = "abcd"}
 *
 * <p>
 * <strong>Example 3:</strong>
 * <p>
 * Input: {@code s = "cba"}, {@code pairs = [[0,1],[1,2]]}
 * <p>
 * Output: {@code "abc"}
 * <p>
 * Explaination:
 * <br>
 * Swap {@code s[0]} and {@code s[1]}, {@code s = "bca"}
 * <br>
 * Swap {@code s[1]} and {@code s[2]}, {@code s = "bac"}
 * <br>
 * Swap {@code s[0]} and {@code s[1]}, {@code s = "abc"}
 *
 * <p>
 * <strong>Constraints:</strong>
 * <ul>
 * <li>{@code 1 <= s.length <= 10^5}</li>
 * <li>{@code 0 <= pairs.length <= 10^5}</li>
 * <li>{@code 0 <= pairs[i][0], pairs[i][1] < s.length}</li>
 * <li>{@code s} only contains lower case English letters.</li>
 * </ul>
 */
public class SmallestStringWithSwaps {
	private SmallestStringWithSwaps() {
		/* This utility class should not be instantiated */
	}

	/**
	 * Time: O((N + M) * log(N))
	 * Space: O(M + N)
	 */
	static class DfsTreeMapHeapSolution {
		public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
			int n = s.length();
			List<Set<Integer>> graph = new ArrayList<>(n);
			for (int i = 0; i < n; i++) {
				graph.add(new HashSet<>());
			}

			for (List<Integer> pair : pairs) {
				int a = pair.get(0);
				int b = pair.get(1);
				graph.get(a).add(b);
				graph.get(b).add(a);
			}

			char[] result = new char[n];
			for (int i = 0; i < n; i++) {
				if (result[i] > 0)
					continue;
				PriorityQueue<Character> letters = new PriorityQueue<>();
				TreeSet<Integer> indexes = new TreeSet<>();
				dfs(i, s, graph, letters, indexes);
				for (int index : indexes) {
					result[index] = letters.poll();
				}
			}
			return new String(result);
		}

		private void dfs(int index, String s, List<Set<Integer>> graph, PriorityQueue<Character> letters,
				TreeSet<Integer> indexes) {
			letters.add(s.charAt(index));
			indexes.add(index);
			for (int i : graph.get(index)) {
				if (!indexes.contains(i)) {
					dfs(i, s, graph, letters, indexes);
				}
			}
		}
	}

	/**
	 * Time: O(M + N * log(N))
	 * Space: O(N + M)
	 */
	static class BfsSortingSolution {
		public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
			int n = s.length();
			List<List<Integer>> graph = new ArrayList<>(n);
			for (int i = 0; i < n; i++) {
				graph.add(new ArrayList<>());
			}

			for (List<Integer> pair : pairs) {
				int a = pair.get(0);
				int b = pair.get(1);
				graph.get(a).add(b);
				graph.get(b).add(a);
			}

			char[] result = new char[n];
			boolean[] visited = new boolean[n];
			for (int i = 0; i < n; i++) {
				if (visited[i]) {
					continue;
				}
				List<Character> letters = new ArrayList<>();
				List<Integer> indexes = new ArrayList<>();

				bfs(i, s, graph, letters, indexes, visited);

				indexes.sort(Comparator.naturalOrder());
				letters.sort(Comparator.naturalOrder());
				for (int j = 0; j < indexes.size(); j++) {
					result[indexes.get(j)] = letters.get(j);
				}
			}
			return new String(result);
		}

		private void bfs(int index, String s, List<List<Integer>> graph, List<Character> letters, List<Integer> indexes,
				boolean[] visited) {
			Queue<Integer> queue = new ArrayDeque<>();
			queue.offer(index);
			visited[index] = true;
			while (!queue.isEmpty()) {
				int cur = queue.poll();
				indexes.add(cur);
				letters.add(s.charAt(cur));
				for (int next : graph.get(cur)) {
					if (!visited[next]) {
						visited[next] = true;
						queue.offer(next);
					}
				}
			}
		}
	}

	/**
	 * Time: O(M + N * log(N))
	 * Space: O(N)
	 */
	static class DsuHeapSolution {
		public String smallestStringWithSwaps(
				String s, List<List<Integer>> pairs) {

			int n = s.length();
			DSU dsu = new DSU(n);

			for (List<Integer> pair : pairs) {
				dsu.union(pair.get(0), pair.get(1));
			}

			Map<Integer, PriorityQueue<Character>> groups = new HashMap<>();

			for (int i = 0; i < n; i++) {
				int root = dsu.find(i);

				groups.computeIfAbsent(
						root, k -> new PriorityQueue<>()).offer(s.charAt(i));
			}

			char[] result = new char[n];

			for (int i = 0; i < n; i++) {
				int root = dsu.find(i);
				result[i] = groups.get(root).poll();
			}

			return new String(result);
		}

		private static class DSU {
			private final int[] parent;
			private final int[] size;

			DSU(int n) {
				parent = new int[n];
				size = new int[n];

				for (int i = 0; i < n; i++) {
					parent[i] = i;
					size[i] = 1;
				}
			}

			int find(int x) {
				if (parent[x] != x) {
					parent[x] = find(parent[x]);
				}
				return parent[x];
			}

			void union(int a, int b) {
				int rootA = find(a);
				int rootB = find(b);

				if (rootA == rootB)
					return;

				if (size[rootA] < size[rootB]) {
					int tmp = rootA;
					rootA = rootB;
					rootB = tmp;
				}

				parent[rootB] = rootA;
				size[rootA] += size[rootB];
			}
		}
	}

	/**
	 * Time: O(N + M)
	 * Space: O(N)
	 */
	static class DsuArraySolution {
		public String smallestStringWithSwaps(
				String s, List<List<Integer>> pairs) {

			int n = s.length();
			DSU dsu = new DSU(n);

			for (List<Integer> pair : pairs) {
				dsu.union(pair.get(0), pair.get(1));
			}

			Map<Integer, int[]> groups = new HashMap<>();

			for (int i = 0; i < n; i++) {
				int root = dsu.find(i);

				int[] counter = groups.computeIfAbsent(
						root, k -> new int[26]);
				counter[s.charAt(i) - 'a']++;
			}

			char[] result = new char[n];

			for (int i = 0; i < n; i++) {
				int root = dsu.find(i);
				result[i] = getLetter(groups.get(root));
			}

			return new String(result);
		}

		private char getLetter(int[] counter) {
			char ch = 0;
			for (int i = 0; i < 26; i++) {
				if (counter[i] > 0) {
					ch = (char) ('a' + i);
					counter[i]--;
					break;
				}
			}
			return ch;
		}

		private static class DSU {
			private final int[] parent;
			private final int[] size;

			DSU(int n) {
				parent = new int[n];
				size = new int[n];

				for (int i = 0; i < n; i++) {
					parent[i] = i;
					size[i] = 1;
				}
			}

			int find(int x) {
				if (parent[x] != x) {
					parent[x] = find(parent[x]);
				}
				return parent[x];
			}

			void union(int a, int b) {
				int rootA = find(a);
				int rootB = find(b);

				if (rootA == rootB)
					return;

				if (size[rootA] < size[rootB]) {
					int tmp = rootA;
					rootA = rootB;
					rootB = tmp;
				}

				parent[rootB] = rootA;
				size[rootA] += size[rootB];
			}
		}
	}
}
