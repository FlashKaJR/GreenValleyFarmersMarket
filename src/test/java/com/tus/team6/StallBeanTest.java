package com.tus.team6;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalTime;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StallBeanTest {
	private StallBean stallBean;
	private ZoneBean zoneBean;
	private Zone zone;
	private Stall stall;
	private String selectedZoneName;
	private Zone selectedZone;

	@BeforeEach
	public void init() {
		zoneBean = new ZoneBean();
		stallBean = new StallBean();
		Zone z1 = new Zone("Artisan Goods", 25);
		zoneBean.getZoneList().add(new Zone("Fresh Produce", 20));
		zoneBean.getZoneList().add(z1);
		Stall stall1 = new Stall("Large", "Artisan Goods");
		stall1.setVendorName("Vendor A");
		z1.addStall(stall1);
		zoneBean.getZoneList().add(new Zone("Crafts and Demos", 30));
		stallBean.setZoneBean(zoneBean);
	}

	@Test
	public void testVoidInput() {
		stallBean.setZoneName(null);
		stallBean.setZoneBean(null);
		stallBean.setVendorName(null);

		zone = new Zone("Test Zone", 15);
		stall = new Stall("Medium", "Test Zone");
		stall.setVendorName("Test Vendor");
		zoneBean.getZoneList().add(zone);
		zone.addStall(stall);

		stallBean.init();

		assertNull(stallBean.getSelectedZone());
		assertNull(stallBean.getSelectedStall());
	}

	@Test
	public void testGettersAndSetters() {
		Stall stall = new Stall();
		stall.setStallSize("Large");
		stall.setZone("Test Zone");
		stall.setVendorName("Test Vendor");

		assertEquals("Large", stall.getStallSize());
		assertEquals("Test Zone", stall.getZone());
		assertEquals("Test Vendor", stall.getVendorName());

		stallBean.setSelectedStall(stall);
		assertEquals(stall, stallBean.getSelectedStall());

		stallBean.setSelectedZone(zone);
		assertEquals(zone, stallBean.getSelectedZone());
	}
	
	@Test
	public void testInitSetsSelectedZoneAndStallWhenFacesContextIsNull() {
	    ZoneBean zoneBean = new ZoneBean();
	    Zone zone = new Zone("TestZone", 10);
	    Stall stall = new Stall("Medium", "TestZone");
	    stall.setVendorName("TestVendor");
	    zone.addStall(stall);
	    zoneBean.getZoneList().add(zone);

	    StallBean stallBean = new StallBean();
	    stallBean.setZoneBean(zoneBean);
	    stallBean.setZoneName("TestZone");
	    stallBean.setVendorName("TestVendor");
	    stallBean.init(); // FacesContext are null in unit test
	    
	    assertEquals(zone, stallBean.getSelectedZone());
	    assertEquals(stall, stallBean.getSelectedStall());
	    assertEquals("TestVendor", stallBean.getNewStall().getVendorName());
	    assertEquals(stall.getDescription(), stallBean.getNewStall().getDescription());
	    assertEquals(stall.getYTLink(), stallBean.getNewStall().getYTLink());
	}

	@Test
	public void testAddEmptyStall() {
		selectedZoneName = "Artisan Goods";
		for (Zone z : zoneBean.getZoneList()) {
			if (z.getName().equals(selectedZoneName)) {
				selectedZone = z;
			}
		}
		int sizeBefore = selectedZone.getNumStalls();
		stallBean.setSelectedZoneName("");
		stallBean.setStallSize("Large");
		stallBean.addStall();
		assertEquals(sizeBefore, selectedZone.getNumStalls());
	}

	@Test
	public void testAddStall() {
		selectedZoneName = "Artisan Goods";
		for (Zone z : zoneBean.getZoneList()) {
			if (z.getName().equals(selectedZoneName)) {
				selectedZone = z;
			}
		}
		int sizeBefore = selectedZone.getNumStalls();
		stallBean.setSelectedZoneName("Artisan Goods");
		stallBean.setStallSize("Large");
		stallBean.addStall();
		assertEquals(sizeBefore + 1, selectedZone.getNumStalls());
	}

	@Test
	public void testEditStall() {
		stall = new Stall("Large", "Artisan Goods");
		zoneBean.getZoneList().get(1).addStall(stall);
		stallBean.editStall(stall);
		assertTrue(stall.getCanEdit());

		stallBean.setSelectedZoneName("Artisan Goods");
		stallBean.saveAction();
		assertFalse(stall.getCanEdit());
	}
	
	@Test
	public void testUpdateStall() {
		stall = new Stall("Large", "Artisan Goods");
		zoneBean.getZoneList().get(1).addStall(stall);
		Login login = new Login();
		User user = new User();
		user.addStalltoVendorList(stall);
		login.setCurrentUser(user);
		stallBean.setLogin(login);
		stallBean.setSelectedStall(stall);
		
		stall.setStallSize("Medium");
		stall.setZone("Crafts and Demos");
		stallBean.updateStall();
		
		assertEquals("Medium", stall.getStallSize());
		assertEquals("Crafts and Demos", stall.getZone());
	}

	@Test
	public void testUpdateReservedStall() {
		stall = new Stall("Large", "Artisan Goods");
		stall.setAvailable(false);
		stallBean.editStall(stall);
		assertFalse(stall.getCanEdit());
	}

	@Test
	public void testDeleteStall() {
		selectedZoneName = "Artisan Goods";
		for (Zone z : zoneBean.getZoneList()) {
			if (z.getName().equals(selectedZoneName)) {
				selectedZone = z;
			}
		}
		int sizeBefore = selectedZone.getNumStalls();

		stallBean.setSelectedZoneName("Artisan Goods");
		Stall stall = new Stall("Large", "Artisan Goods");
		stallBean.setSelectedStall(stall);
		stallBean.deleteStall();
		assertEquals(sizeBefore - 1, selectedZone.getNumStalls());
	}

	@Test
	public void testUpdateYTLink() {
		Stall stall = new Stall("Small", "Test Zone");
		stall.setYTLink("https://www.youtube.com/watch?v=y80DcT4cuJE");
		stallBean.setSelectedStall(stall);

		Stall stall1 = new Stall("Small", "Test Zone");
		stall1.setYTLink("https://www.youtube.com/watch?v=3AHYwJNuVcA");
		stallBean.setNewStall(stall1);

		stallBean.updateStall();
		assertEquals("https://www.youtube.com/embed/3AHYwJNuVcA", stallBean.getSelectedStall().getYTLink());
	}

	@Test
	public void testUpdateYTLinkShort() {
		Stall stall = new Stall("Small", "Test Zone");
		stall.setYTLink("https://youtu.be/y80DcT4cuJE");
		stallBean.setSelectedStall(stall);

		Stall stall1 = new Stall("Small", "Test Zone");
		stall1.setYTLink("https://youtu.be/3AHYwJNuVcA");
		stallBean.setNewStall(stall1);

		stallBean.updateStall();
		assertEquals("https://www.youtube.com/embed/3AHYwJNuVcA", stallBean.getSelectedStall().getYTLink());
	}

	@Test
	public void testUpdateEmptyYTLink() {
		Stall stall = new Stall("Small", "Test Zone");
		stall.setYTLink("https://www.youtube.com/watch?v=y80DcT4cuJE");
		stallBean.setSelectedStall(stall);

		Stall stall1 = new Stall("Small", "Test Zone");
		stall1.setYTLink("");
		stallBean.setNewStall(stall1);

		stallBean.updateStall();
		assertEquals("", stallBean.getNewStall().getYTLink());
	}

	@Test
	public void testUpdateInvalidYTLink() {
		Stall stall = new Stall("Small", "Test Zone");
		stall.setYTLink("https://www.youtube.com/watch?v=y80DcT4cuJE");
		stallBean.setSelectedStall(stall);

		Stall stall1 = new Stall("Small", "Test Zone");
		stall1.setYTLink("https://www.google.com/");
		stallBean.setNewStall(stall1);
		String result = stallBean.updateStall();
		
		assertEquals("update failed", result);
		assertEquals("https://www.youtube.com/watch?v=y80DcT4cuJE", stallBean.getSelectedStall().getYTLink());
	}

	@Test
	public void testUpdateTimetableDay() {
	    Zone zone = zoneBean.getZoneList().get(1);
	    Stall stall = zone.getStallList().get(0);
	    Day selectedDay = new Day();
	    
	    selectedDay.setName("Friday");
	    selectedDay.setStart(LocalTime.of(15, 15));
	    selectedDay.setEnd(LocalTime.of(21, 42));
	    
	    stallBean.setSelectedDay(selectedDay);
	    stallBean.setSelectedStall(stall);
	    assertEquals(stall.getTimetable().getSchedule().get(4).getStart(), LocalTime.of(6, 0));
	    stallBean.updateTimetableDay();

	    assertEquals(stall.getTimetable().getSchedule().get(4).getStart(), LocalTime.of(15, 15));
	    assertEquals(stall.getTimetable().getSchedule().get(4).getEnd(), LocalTime.of(21, 42));
	}
	
	@Test
	public void testUpdateTimetableDayNullSelectDay() {
	    Zone zone = zoneBean.getZoneList().get(1);
	    Stall stall = zone.getStallList().get(0);
	    Day selectedDay = null;
	    
	    stallBean.setSelectedDay(selectedDay);
	    stallBean.setSelectedStall(stall);
	    stallBean.updateTimetableDay();

	    assertEquals(stall.getTimetable().getSchedule().get(4).getStart(), LocalTime.of(6, 00));
	}
	
	@Test
	public void testUpdateTimetableDayNullSelectedStall() {
	    Zone zone = zoneBean.getZoneList().get(1);
	    Stall stall = zone.getStallList().get(0);
	    Day selectedDay = new Day();
	    
	    selectedDay.setName("Friday");
	    selectedDay.setStart(LocalTime.of(15, 15));
	    selectedDay.setEnd(LocalTime.of(21, 42));
	    
	    stallBean.setSelectedDay(selectedDay);
	    stallBean.setSelectedStall(null);
	    stallBean.updateTimetableDay();

	    assertEquals(stall.getTimetable().getSchedule().get(4).getStart(), LocalTime.of(6, 00));
	}
	
	@Test
	public void testOnDayChange() {
	    Zone zone = zoneBean.getZoneList().get(1);
	    Stall stall = zone.getStallList().get(0);
		stallBean.setSelectedDayName("Friday");
		stallBean.setSelectedStall(stall);
		stallBean.onDayChange();
		Day selectedDay = stallBean.getSelectedDay();
		
		assertEquals(selectedDay.getName(), "Friday");
	}
	
	@Test
	public void testOnDayChangeSelectedDayNull() {
	    Zone zone = zoneBean.getZoneList().get(1);
	    Stall stall = zone.getStallList().get(0);
		stallBean.setSelectedDayName(null);
		stallBean.setSelectedStall(stall);
		stallBean.onDayChange();
		Day selectedDay = stallBean.getSelectedDay();
		
		assertEquals(selectedDay.getName(), "");
	}
	@Test
	public void testOnDayChangeSelectedDayEmpty() {
		
		// get second zone, has stall
	    Zone zone = zoneBean.getZoneList().get(1);
	    Stall stall = zone.getStallList().get(0);
		stallBean.setSelectedDayName("");
		stallBean.setSelectedStall(stall);
		
		assertEquals(stallBean.getSelectedDayName(), "");
	}
	
	@Test
	public void testOnDayChangeSelectedStallNull() {
		
		stallBean.setSelectedDayName("Friday");
		stallBean.setSelectedStall(null);
		stallBean.onDayChange();
		Day selectedDay = stallBean.getSelectedDay();
		
		assertEquals(selectedDay.getName(), "");
	}
	
	@Test
	public void testGetAndSetters() {
		// StallCount
		int count = stallBean.getStallCount();
		assertEquals(1, count);
		
		// Login
		stallBean.setLogin(new Login());
		assertNotNull(stallBean.getLogin());
		
		// StatusMessage
		stallBean.setStatusMessage("Test message");
		assertEquals("Test message", stallBean.getStatusMessage());
		
		// Owner
		User owner = new User();
		Stall stall = new Stall("Small", "Test Zone");
		owner.addStalltoVendorList(stall);
		stallBean.getLogin().setCurrentUser(owner);
		stallBean.setSelectedStall(stall);
		assertTrue(stallBean.isOwner());
		
		// SelectedZoneName
		stallBean.setSelectedZoneName("Artisan Goods");
		assertEquals("Artisan Goods", stallBean.getSelectedZoneName());
		
		// ZoneBean
		stallBean.setZoneBean(zoneBean);
		assertNotNull(stallBean.getZoneBean());
		
		// ZoneName
		stallBean.setZoneName("Artisan Goods");
		assertEquals("Artisan Goods", stallBean.getZoneName());
		
		// StallSize
		stallBean.setStallSize("Large");
		assertEquals("Large", stallBean.getStallSize());
		
		// VendorName
		stallBean.setVendorName("Test Vendor");
		assertEquals("Test Vendor", stallBean.getVendorName());
		
		// getStallsByVendor
		ArrayList<Stall> s = stallBean.getStallsByVendor("Vendor A");
		assertNotNull(s);
	}
	
	@Test
	public void testGetSelectedZoneStalls () {
		ArrayList<Stall> selectedZoneStalls = stallBean.getSelectedZoneStalls();
		assertNotNull(selectedZoneStalls);
		assertEquals(0, selectedZoneStalls.size());
	}

}