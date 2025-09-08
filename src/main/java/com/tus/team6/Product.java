package com.tus.team6;


public class Product {
	
	private String productName;
	private String productDescription;
	private double price;
	private String vendorName;
	private int stallId;
	
	public int getStallId() {
		return stallId;
	}

	public void setStallId(int stallId) {
		this.stallId = stallId;
	}

	public Product() {
		
	}

	public Product(String name, double price, String description) {
		super();
		this.productName = name;
		this.productDescription = description;
		this.price = price;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getProductDescription() {
		return productDescription;
	}
	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getVendorName() {
		return vendorName;
	}
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	@Override
	public String toString() {
		return "Product [productName=" + productName + ", productDescription=" + productDescription + ", price=" + price
				+ ", vendorName=" + vendorName + ", stallId=" + stallId + "]";
	}
	
}
