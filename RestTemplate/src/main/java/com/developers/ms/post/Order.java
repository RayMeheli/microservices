package com.developers.ms.post;

public class Order {
	private int quantity;
	private String Product;

	/**
	 * @param quantity
	 * @param product
	 */
	public Order(int quantity, String product) {
		this.quantity = quantity;
		Product = product;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public String getProduct() {
		return Product;
	}
	public void setProduct(String product) {
		Product = product;
	}
	@Override
	public String toString() {
		return "Order [quantity=" + quantity + ", Product=" + Product + "]";
	}


}
