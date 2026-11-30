package com.hramn.algo.medium;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class ApplyDiscountEveryNOrdersTest {

	private static final double DELTA = 1e-6;

	@FunctionalInterface
	interface CashierFactory {
		ApplyDiscountEveryNOrders.CashierInterface create(
				int n, int discount, int[] products, int[] prices);
	}

	static Stream<Arguments> implementations() {
		return Stream.of(
				Arguments.of(
						"ArraySolution",
						(CashierFactory) ApplyDiscountEveryNOrders.ArraySolution.Cashier::new),
				Arguments.of(
						"HashMapSolution",
						(CashierFactory) ApplyDiscountEveryNOrders.HashMapSolution.Cashier::new));
	}

	@ParameterizedTest(name = "{0}")
	@MethodSource("implementations")
	void testLeetCodeExample(String name, CashierFactory factory) {
		// [3,50,[1,2,3,4,5,6,7],[100,200,300,400,300,200,100]]
		var cashier = factory.create(
				3,
				50,
				new int[] { 1, 2, 3, 4, 5, 6, 7 },
				new int[] { 100, 200, 300, 400, 300, 200, 100 });

		// [[1,2],[1,2]]
		assertEquals(500.0, cashier.getBill(
				new int[] { 1, 2 },
				new int[] { 1, 2 }),
				DELTA);

		// [[3,7],[10,10]]
		assertEquals(4000.0, cashier.getBill(
				new int[] { 3, 7 },
				new int[] { 10, 10 }),
				DELTA);

		// [[1,2,3,4,5,6,7],[1,1,1,1,1,1,1]]
		assertEquals(800.0, cashier.getBill(
				new int[] { 1, 2, 3, 4, 5, 6, 7 },
				new int[] { 1, 1, 1, 1, 1, 1, 1 }),
				DELTA);

		assertEquals(4000.0, cashier.getBill(
				new int[] { 4 },
				new int[] { 10 }),
				DELTA);

		assertEquals(4000.0, cashier.getBill(
				new int[] { 7, 3 },
				new int[] { 10, 10 }),
				DELTA);

		assertEquals(7350.0, cashier.getBill(
				new int[] { 7, 5, 3, 1, 6, 4, 2 },
				new int[] { 10, 10, 10, 9, 9, 9, 7 }),
				DELTA);

		assertEquals(2500.0, cashier.getBill(
				new int[] { 2, 3, 5 },
				new int[] { 5, 3, 2 }),
				DELTA);
	}
}
