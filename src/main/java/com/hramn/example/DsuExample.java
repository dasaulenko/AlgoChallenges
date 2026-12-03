package com.hramn.example;

public class DsuExample {
	private final int[] parent;
	private final int[] size;

	public DsuExample(int n) {
		parent = new int[n];
		size = new int[n];

		for (int i = 0; i < n; i++) {
			parent[i] = i;
			size[i] = 1;
		}
	}

	public int find(int x) {
		if (parent[x] != x) {
			parent[x] = find(parent[x]);
		}
		return parent[x];
	}

	public boolean union(int x, int y) {
		int rootX = find(x);
		int rootY = find(y);

		if (rootX == rootY) {
			return false;
		}

		if (size[rootX] < size[rootY]) {
			int temp = rootX;
			rootX = rootY;
			rootY = temp;
		}

		parent[rootY] = rootX;
		size[rootX] += size[rootY];

		return true;
	}

	public boolean connected(int x, int y) {
		return find(x) == find(y);
	}
}