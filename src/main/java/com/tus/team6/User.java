package com.tus.team6;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import javax.faces.bean.ManagedBean;


@ManagedBean(name = "user")
public class User implements Serializable {
	private static final long serialVersionUID = 1L;
	private String firstName;
	private String lastName;
	private String emailAddress;
	private String password;
	private boolean isAdmin;
	private double cashOwed;
	private ArrayList<Stall> vendorStalls = new ArrayList<>();
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}

	public User(String firstName, String lastName, String emailAddress, String password, boolean isAdmin) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.emailAddress = emailAddress;
		this.password = password;
		this.isAdmin = isAdmin;
		this.setCashOwed(0);
	}
	
	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}


	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	

	public boolean getIsAdmin() {
		return isAdmin;
	}

	public void setIsAdmin(boolean isAdmin) {
		this.isAdmin = isAdmin;
	}

	public double getCashOwed() {
		return cashOwed;
	}

	public void setCashOwed(double cashOwed) {
		this.cashOwed = cashOwed;
	}
	
	public void addStalltoVendorList(Stall stall) {

		this.vendorStalls.add(stall);

	}
	
	public ArrayList<Stall> getVendorStalls() {
		return vendorStalls;
	}

	public void setVendorStalls(ArrayList<Stall> vendorStalls) {
		this.vendorStalls = vendorStalls;
	}
	
	public int getVendorNumStalls() {
		return vendorStalls.size();
	}
	
	public ArrayList<Product> getVendorAllProductsLists() {

		ArrayList<Product> allProductList = new ArrayList<Product>();

		for (Stall stall : vendorStalls) {

			ArrayList<Product> productList = stall.getProduct();

			allProductList.addAll(productList);

		}

		return allProductList;

	}

	public int getVendorProductCount() {

		ArrayList<Product> productList = getVendorAllProductsLists();
		
		if (productList == null) {
			return 0;
		}
		else {
			return productList.size();
		}

	}
	
	
	public double getVendorProductMax() {

		ArrayList<Product> productList = getVendorAllProductsLists();
		
		if (productList.isEmpty() || productList == null) {
			return 0.0;
		}
		else {
			return Collections.max(productList, Comparator.comparing(Product::getPrice)).getPrice();
		}

	}

	public double getVendorProductMin() {

		ArrayList<Product> productList = getVendorAllProductsLists();
		
		if (productList.isEmpty() || productList == null) {
			return 0.0;
		}
		else {
			return Collections.min(productList, Comparator.comparing(Product::getPrice)).getPrice();
		}

	}
	
	public double getVendorProductAvg() {

		ArrayList<Product> productList = getVendorAllProductsLists();
		
		if (productList.isEmpty() || productList == null) {
			return 0.0;
		}
		else {
			double price = 0;
			
			for (Product product : productList) {
				price += product.getPrice();
			}
			
			return price/productList.size();
		}

	}
	
	
		
	

}
