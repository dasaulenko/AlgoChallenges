package com.hramn.algo.medium;

import java.util.HashMap;
import java.util.Map;

/**
 * <strong>1357. Apply Discount Every n Orders</strong>
 *
 * <p>
 * <strong>Difficulty:</strong> Medium
 * <br>
 * <strong>LeetCode:</strong>
 * <a href="https://leetcode.com/problems/apply-discount-every-n-orders/">
 * 1357. Apply Discount Every n Orders</a>
 * <br>
 * <strong>Topic:</strong> array, hash table, design
 *
 * <hr>
 *
 * <p>
 * There is a supermarket that is frequented by many customers. The products
 * sold at the supermarket are represented as two parallel integer arrays
 * {@code products} and {@code prices}, where the {@code ith} product has an ID
 * of {@code products[i]} and a price of {@code prices[i]}.
 *
 * <p>
 * When a customer is paying, their bill is represented as two parallel integer
 * arrays {@code product} and {@code amount}, where the {@code jth} product they
 * purchased has an ID of {@code product[j]}, and {@code amount[j]} is how much
 * of the product they bought. Their subtotal is calculated as the sum of each
 * {@code amount[j] * (price of the jth product)}.
 *
 * <p>
 * The supermarket decided to have a sale. Every {@code nth} customer paying for
 * their groceries will be given a percentage discount. The discount amount is
 * given by {@code discount}, where they will be given {@code discount} percent
 * off their subtotal. More formally, if their subtotal is {@code bill}, then
 * they would actually pay {@code bill * ((100 - discount) / 100)}.
 *
 * <p>
 * Implement the {@code Cashier} class:
 * <ul>
 * <li>{@code Cashier(int n, int discount, int[] products, int[] prices)}
 * Initializes the object with {@code n}, the {@code discount}, and the
 * {@code products} and their {@code prices}.</li>
 * <li>{@code double getBill(int[] product, int[] amount)} Returns the final
 * total of the bill with the discount applied (if any). Answers within
 * {@code 10^-5} of the actual value will be accepted.</li>
 * </ul>
 *
 * <p>
 * <strong>Example 1:</strong>
 * <p>
 * Input:
 * <br>
 * {@code ["Cashier","getBill","getBill","getBill","getBill","getBill","getBill","getBill"]}
 * <br>
 * {@code [[3,50,[1,2,3,4,5,6,7],[100,200,300,400,300,200,100]],[[1,2],[1,2]],[[3,7],[10,10]],[[1,2,3,4,5,6,7],[1,1,1,1,1,1,1]],[[4],[10]],[[7,3],[10,10]],[[7,5,3,1,6,4,2],[10,10,10,9,9,9,7]],[[2,3,5],[5,3,2]]]}
 * <p>
 * Output:
 * <br>
 * {@code [null,500.0,4000.0,800.0,4000.0,4000.0,7350.0,2500.0]}
 * <p>
 * Explanation:
 * <br>
 * {@code Cashier cashier = new Cashier(3,50,[1,2,3,4,5,6,7],[100,200,300,400,300,200,100]);}
 * <br>
 * {@code cashier.getBill([1,2],[1,2]);                        // return 500.0. 1st customer, no discount.}
 * <br>
 * {@code                                                      // bill = 1 * 100 + 2 * 200 = 500.}
 * <br>
 * {@code cashier.getBill([3,7],[10,10]);                      // return 4000.0. 2nd customer, no discount.}
 * <br>
 * {@code                                                      // bill = 10 * 300 + 10 * 100 = 4000.}
 * <br>
 * {@code cashier.getBill([1,2,3,4,5,6,7],[1,1,1,1,1,1,1]);    // return 800.0. 3rd customer, 50% discount.}
 * <br>
 * {@code                                                      // Original bill = 1600}
 * <br>
 * {@code                                                      // Actual bill = 1600 * ((100 - 50) / 100) = 800.}
 * <br>
 * {@code cashier.getBill([4],[10]);                           // return 4000.0. 4th customer, no discount.}
 * <br>
 * {@code cashier.getBill([7,3],[10,10]);                      // return 4000.0. 5th customer, no discount.}
 * <br>
 * {@code cashier.getBill([7,5,3,1,6,4,2],[10,10,10,9,9,9,7]); // return 7350.0. 6th customer, 50% discount.}
 * <br>
 * {@code                                                      // Original bill = 14700, but with}
 * <br>
 * {@code                                                      // Actual bill = 14700 * ((100 - 50) / 100) = 7350.}
 * <br>
 * {@code cashier.getBill([2,3,5],[5,3,2]);                    // return 2500.0.  7th customer, no discount.}
 *
 * <p>
 * <strong>Constraints:</strong>
 * <ul>
 * <li>{@code 1 <= n <= 10^4}</li>
 * <li>{@code 0 <= discount <= 100}</li>
 * <li>{@code 1 <= products.length <= 200}</li>
 * <li>{@code prices.length == products.length}</li>
 * <li>{@code 1 <= products[i] <= 200}</li>
 * <li>{@code 1 <= prices[i] <= 1000}</li>
 * <li>The elements in {@code products} are unique.</li>
 * <li>{@code 1 <= product.length <= products.length}</li>
 * <li>{@code amount.length == product.length}</li>
 * <li>{@code product[j]} exists in {@code products}.</li>
 * <li>{@code 1 <= amount[j] <= 1000}</li>
 * <li>The elements of {@code product} are unique.</li>
 * <li>At most {@code 1000} calls will be made to {@code getBill}.</li>
 * <li>Answers within {@code 10^-5} of the actual value will be accepted.</li>
 * </ul>
 */
public class ApplyDiscountEveryNOrders {
	private ApplyDiscountEveryNOrders() {
		/* This utility class should not be instantiated */
	}

	static interface CashierInterface {
		double getBill(int[] product, int[] amount);
	}

	static class ArraySolution {
		private ArraySolution() {
			/* This utility class should not be instantiated */
		}

		static class Cashier implements CashierInterface {

			private final int n;
			private final int discount;
			private final int[] prices = new int[201];
			private int customerNumber = 1;

			public Cashier(int n, int discount, int[] products, int[] prices) {
				this.n = n;
				this.discount = discount;
				for (int i = 0; i < products.length; i++) {
					this.prices[products[i]] = prices[i];
				}
			}

			public double getBill(int[] product, int[] amount) {
				double sum = 0;
				for (int i = 0; i < product.length; i++) {
					sum += prices[product[i]] * amount[i];
				}
				if (customerNumber % n == 0) {
					sum *= (double) (100 - discount) / 100;
				}
				customerNumber++;
				return sum;
			}
		}

		/**
		 * Your Cashier object will be instantiated and called as such:
		 * Cashier obj = new Cashier(n, discount, products, prices);
		 * double param_1 = obj.getBill(product,amount);
		 */
	}

	static class HashMapSolution {
		private HashMapSolution() {
			/* This utility class should not be instantiated */
		}

		static class Cashier implements CashierInterface {

			private final int n;
			private final int discount;
			private final Map<Integer, Integer> prices = new HashMap<>();
			private int customerNumber = 1;

			public Cashier(int n, int discount, int[] products, int[] prices) {
				this.n = n;
				this.discount = discount;
				for (int i = 0; i < products.length; i++) {
					this.prices.put(products[i], prices[i]);
				}
			}

			public double getBill(int[] product, int[] amount) {
				double sum = 0;
				for (int i = 0; i < product.length; i++) {
					sum += prices.get(product[i]) * amount[i];
				}
				if (customerNumber % n == 0) {
					sum *= (double) (100 - discount) / 100;
				}
				customerNumber++;
				return sum;
			}
		}

		/**
		 * Your Cashier object will be instantiated and called as such:
		 * Cashier obj = new Cashier(n, discount, products, prices);
		 * double param_1 = obj.getBill(product,amount);
		 */
	}
}
