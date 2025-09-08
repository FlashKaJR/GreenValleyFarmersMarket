package com.tus.team6;

import static org.junit.jupiter.api.Assertions.*;


import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StallTest {
	
	private Stall stall;
	ArrayList<Stall> stallList;
	Stall lastStall;
	ZoneBean zoneBean;
	
	@BeforeEach
	public void init() {
		stall = new Stall();
		stallList = new ArrayList<Stall>();
		lastStall = null;
		zoneBean = new ZoneBean();
		// Ensure zoneBean has the required zone for tests
		Zone freshProduceZone = new Zone("Fresh Produce", 20);
		zoneBean.getZoneList().add(freshProduceZone);
	}
	
	@Test
	public void testSmallStallCreation() {
		Stall stall = new Stall("Small", "Fresh Produce");
		assertEquals("Small", stall.getStallSize());
	}
	
	@Test
	public void testMediumStallCreation() {
		Stall stall = new Stall("Medium", "Fresh Produce");
		assertEquals("Medium", stall.getStallSize());
	}
	
	@Test
	public void testLargeStallCreation() {
		Stall stall = new Stall("Large", "Fresh Produce");
		assertEquals("Large", stall.getStallSize());
	}
	
	@Test
	public void testSmallStallToZone() {
		stall.setStallSize("Small");
		stall.setZone("Fresh Produce");
		stall.setZoneBean(zoneBean);
		stall.createStall();
		
		for (Zone z : zoneBean.getZoneList()) {
			if (z.getName().equals(stall.getZone())) {
				stallList = z.getStallList();
			}
		}
		lastStall = stallList.get(stallList.size()-1);
		assertEquals("Small", lastStall.getStallSize());
	}
	
	@Test
	public void testMediumStallToZone() {
		stall.setStallSize("Medium");
		stall.setZone("Fresh Produce");
		stall.setZoneBean(zoneBean);
		stall.createStall();
		
		for (Zone z : zoneBean.getZoneList()) {
			if (z.getName().equals(stall.getZone())) {
				stallList = z.getStallList();
			}
		}
		lastStall = stallList.get(stallList.size()-1);
		assertEquals("Medium", lastStall.getStallSize());
	}
	
	@Test
	public void testLargeStallToZone() {
		stall.setStallSize("Large");
		stall.setZone("Fresh Produce");
		stall.setZoneBean(zoneBean);
		stall.createStall();
		
		for (Zone z : zoneBean.getZoneList()) {
			if (z.getName().equals(stall.getZone())) {
				stallList = z.getStallList();
			}
		}
		lastStall = stallList.get(stallList.size()-1);
		assertEquals("Large", lastStall.getStallSize());
	}
	
	@Test
	public void testUnknownZone() { // Just refreshes the page, nothing is added
		stall.setStallSize("Large");
		stall.setZone("Unknown Zone");
		stall.setZoneBean(zoneBean);
		stall.createStall();
		
		for (Zone z : zoneBean.getZoneList()) {
			if (z.getName().equals(stall.getZone())) {
				stallList = z.getStallList();
			}
		}
		
		assertEquals(0, stallList.size());
	}
	
	@Test
	public void testSettersAndGetters() {
		stall.setStallSize("Medium");
        stall.setZone("Zone1");
        stall.setVendorName("Vendor1");
        stall.setAvailable(true);
        stall.setZoneBean(zoneBean);
        stall.setCanEdit(true);
        stall.setPrice(100.0);
        
        ArrayList<Product> products = new ArrayList<>();
        stall.setProduct(products);

        assertEquals("Medium", stall.getStallSize());
        assertEquals("Zone1", stall.getZone());
        assertEquals("Vendor1", stall.getVendorName());
        assertTrue(stall.isAvailable());
        assertEquals(zoneBean, stall.getZoneBean());
        assertTrue(stall.getCanEdit());
        assertEquals(100.0, stall.getPrice());
        assertSame(products, stall.getProduct());
	}
	
	@Test
	public void testAssignVendor() {
		stall.assignVendor("Vendor1");
		assertEquals("Vendor1", stall.getVendorName());
		assertTrue(!stall.isAvailable());
	}
	
	@Test
	public void testStallId() {
		stall.setStallID(5);
		assertEquals(5, stall.getStallID());
	}
	
	@Test
	public void testReturnIfAvailable() {
		stall.setAvailable(true);
		assertEquals(stall, stall.returnIfAvailable());
		
		stall.setAvailable(false);
		assertEquals(null, stall.returnIfAvailable());
	}
	
	@Test
	public void testStallToString() {
		stall.setStallID(0);
		stall.setStallSize("Large");
		stall.setZone("Fresh Produce");
		stall.setVendorName("Vendor1");
		stall.setAvailable(true);
		System.out.println(stall.toString());
		String expected = "Stall [vendorName=Vendor1, stallSize=Large, zone=Fresh Produce, price=0.0, available=true, canEdit=false, stallID=0]";
		assertEquals(expected, stall.toString());
	}
	
	
}