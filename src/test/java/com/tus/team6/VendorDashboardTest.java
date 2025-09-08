package com.tus.team6;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class VendorDashboardTest {
	
	ZoneBean zoneBean;
	User user1;
	
	@BeforeEach
	public void init() {
		
		// Create Zonebean
		zoneBean = new ZoneBean();
		
		// Create and add User
		user1 = new User("Ethan", "Cole", "example1@gmail.com", "Password123", false);
		
		//Create Zone
		Zone z1 = new Zone("Fresh Produce", 20);
		
		// Create Stall assign vendor and price
		Stall s1 = new Stall("Large", "Fresh Produce");
		s1.assignVendor("Ethan Cole");
		s1.setPrice(20.0);
		
		// Add Stall to user vendor list
		user1.addStalltoVendorList(s1);
		
		// Create product list
		ArrayList<Product> products1 = new ArrayList<>();
		products1.add(new Product("Apple", 1.00, "Fresh and juicy apples from local orchards."));
		products1.add(new Product("Banana", 0.50, "Sweet bananas, perfect for snacking."));
		s1.setProduct(products1);
		
		// add stall
		z1.addStall(s1);
		
		zoneBean.getZoneList().add(z1);
	}
	
	@Test
	public void TestGetVendorAllProductsLists() {
		
		
		assertEquals(2, user1.getVendorAllProductsLists().size());
		
	}
	
	@Test
	public void TestGetVendorProductCount() {
		assertEquals(2, user1.getVendorProductCount());
	}
	
	@Test
	public void getVendorProductMax() {
		
		assertEquals(1.00 ,user1.getVendorProductMax());
		
	}
	
	@Test
	public void getVendorProductMin() {
		
		assertEquals(0.50 ,user1.getVendorProductMin());
		
	}
	
	@Test
	public void getVendorProductAvg() {
		
		assertEquals(0.75, user1.getVendorProductAvg());
		
	}
	
}
