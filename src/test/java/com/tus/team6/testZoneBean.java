package com.tus.team6;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class testZoneBean {

	private ZoneBean zoneBean;
	private int beforeZoneListSize;

	@BeforeEach
	public void init() {
		zoneBean = new ZoneBean();

		zoneBean.getZoneList().add(new Zone("Fresh Produce", 20));
		zoneBean.getZoneList().add(new Zone("Artisan Goods", 25));
		zoneBean.getZoneList().add(new Zone("Crafts and Demos", 30));

		beforeZoneListSize = zoneBean.getZoneList().size();

	}

	@Test
	public void testAddZoneEmpty() {
		Zone zone = new Zone();
		zoneBean.setNewZone(zone);
		zoneBean.addZone();

		int zoneCount = zoneBean.getZoneList().size();

		// 3 are made in the constructor by default, no new zone is added
		assertEquals(beforeZoneListSize, zoneCount);
	}

	@Test
	public void testAddZoneWhiteSpaces() {
		Zone zone = new Zone("    ", 10);
		zoneBean.setNewZone(zone);
		zoneBean.addZone();

		int zoneCount = zoneBean.getZoneList().size();
		assertEquals(beforeZoneListSize, zoneCount);
	}

	@Test
	public void testAddZoneDuplicateName() {
		// Make zone object with name and capacity
		Zone zone = new Zone("Fresh Produce", 10);

		// Set created zone as the zone to be added
		zoneBean.setNewZone(zone);
		zoneBean.addZone();

		// Set the same zone as the zone to be added next
		zoneBean.setNewZone(zone);
		zoneBean.addZone();

		// Remains 4 as Duplicate should not be added
		int zoneCount = zoneBean.getZoneList().size();
		assertEquals(beforeZoneListSize, zoneCount);
	}

	@Test
	public void testAddZone() {
		Zone zone = new Zone("Zone1", 10);

		zoneBean.setNewZone(zone);
		zoneBean.addZone();

		int zoneCount = zoneBean.getZoneList().size();
		assertEquals(beforeZoneListSize + 1, zoneCount);
	}

	@Test
	public void testUpdateZone() {

		Zone zone = zoneBean.getZoneList().get(0);
		zoneBean.setSelectedZone(zone);

		String firstZoneName = zoneBean.getZoneList().get(0).getName();
		int firstZoneSize = zoneBean.getZoneList().get(0).getMaxCapacity();

		assertEquals(firstZoneName, zoneBean.getZoneList().get(0).getName());
		assertEquals(firstZoneSize, zoneBean.getZoneList().get(0).getMaxCapacity());

		zoneBean.getUpdatedZone().setName("New Name");
		zoneBean.getUpdatedZone().setMaxCapacity(50);

		zoneBean.updateZone();

		// Zone name and capacity changed
		assertEquals("New Name", zoneBean.getZoneList().get(0).getName());
		assertEquals(50, zoneBean.getZoneList().get(0).getMaxCapacity());

	}

	@Test
	public void testUpdateZoneName() {

		String firstZoneName = zoneBean.getZoneList().get(0).getName();
		int firstZoneSize = zoneBean.getZoneList().get(0).getMaxCapacity();

		// Zone Name changed
		assertEquals(firstZoneName, zoneBean.getZoneList().get(0).getName());
		assertEquals(firstZoneSize, zoneBean.getZoneList().get(0).getMaxCapacity());

		Zone zone = zoneBean.getZoneList().get(0);
		zoneBean.setSelectedZone(zone);
		zoneBean.getUpdatedZone().setName("New Name");
		zoneBean.updateZone();

		// Zone Name changed
		assertEquals("New Name", zoneBean.getZoneList().get(0).getName());
		assertEquals(firstZoneSize, zoneBean.getZoneList().get(0).getMaxCapacity());

	}

	@Test
	public void testUpdateZoneCapacity() {

		String firstZoneName = zoneBean.getZoneList().get(0).getName();

		Zone zone = zoneBean.getZoneList().get(0);
		zoneBean.setSelectedZone(zone);
		zoneBean.getUpdatedZone().setMaxCapacity(50);
		zoneBean.updateZone();

		// Zone capacity changed to 50
		assertEquals(firstZoneName, zoneBean.getZoneList().get(0).getName());
		assertEquals(50, zoneBean.getZoneList().get(0).getMaxCapacity());

	}

	@Test
	public void testUpdateZoneNoSelection() {

		String firstZoneName = zoneBean.getZoneList().get(0).getName();
		int firstZoneSize = zoneBean.getZoneList().get(0).getMaxCapacity();

		assertEquals(firstZoneName, zoneBean.getZoneList().get(0).getName());
		assertEquals(firstZoneSize, zoneBean.getZoneList().get(0).getMaxCapacity());

		zoneBean.getUpdatedZone().setName("New Name");
		zoneBean.getUpdatedZone().setMaxCapacity(50);
		zoneBean.updateZone();

		// Remains unchanged
		assertEquals(firstZoneName, zoneBean.getZoneList().get(0).getName());
		assertEquals(firstZoneSize, zoneBean.getZoneList().get(0).getMaxCapacity());

	}

	@Test
	public void testUpdateZoneDuplicateName() {

		String firstZoneName = zoneBean.getZoneList().get(0).getName();
		int firstZoneSize = zoneBean.getZoneList().get(0).getMaxCapacity();
		String duplicateName = zoneBean.getZoneList().get(1).getName();

		Zone zone = zoneBean.getZoneList().get(0);
		zoneBean.setSelectedZone(zone);
		zoneBean.getUpdatedZone().setName(duplicateName);
		zoneBean.updateZone();

		// Remains unchanged
		assertEquals(firstZoneName, zoneBean.getZoneList().get(0).getName());
		assertEquals(firstZoneSize, zoneBean.getZoneList().get(0).getMaxCapacity());

	}

	@Test
	public void testUpdateZoneUpdatedZoneNameNull() {

		String firstZoneName = zoneBean.getZoneList().get(0).getName();
		int firstZoneSize = zoneBean.getZoneList().get(0).getMaxCapacity();

		Zone zone = zoneBean.getZoneList().get(0);

		// Set selected zone to null
		zoneBean.setSelectedZone(null);

		// Update zone
		zoneBean.getUpdatedZone();
		zoneBean.updateZone();

		// Remains unchanged
		assertEquals(firstZoneName, zoneBean.getZoneList().get(0).getName());
		assertEquals(firstZoneSize, zoneBean.getZoneList().get(0).getMaxCapacity());

	}

	@Test
	public void testUpdateZoneUpdatedZoneNull() {

		String firstZoneName = zoneBean.getZoneList().get(0).getName();
		int firstZoneSize = zoneBean.getZoneList().get(0).getMaxCapacity();

		Zone zone = zoneBean.getZoneList().get(0);

		// Set selected zone to null
		zoneBean.setSelectedZone(zone);

		// set updated zone to null
		zoneBean.setUpdatedZone(null);

		// Update zone
		zoneBean.getUpdatedZone();
		zoneBean.updateZone();

		// Remains unchanged
		assertEquals(firstZoneName, zoneBean.getZoneList().get(0).getName());
		assertEquals(firstZoneSize, zoneBean.getZoneList().get(0).getMaxCapacity());

	}

	@Test
	public void testUpdateZoneBlankName() {

		String firstZoneName = zoneBean.getZoneList().get(0).getName();
		int firstZoneSize = zoneBean.getZoneList().get(0).getMaxCapacity();

		Zone zone = zoneBean.getZoneList().get(0);

		// Set selected zone to null
		zoneBean.setSelectedZone(zone);

		// set zone name to blank
		zoneBean.getUpdatedZone().setName("   ");

		// Update zone
		zoneBean.getUpdatedZone();
		zoneBean.updateZone();

		// Remains unchanged
		assertEquals(firstZoneName, zoneBean.getZoneList().get(0).getName());
		assertEquals(firstZoneSize, zoneBean.getZoneList().get(0).getMaxCapacity());

	}

	@Test
	public void testUpdateZoneNameStallZoneNameAlsoChanges() {

		Zone zone = zoneBean.getZoneList().get(0);

		Stall stall = new Stall("Large", zone.getName());
		zone.addStall(stall);

		zoneBean.setSelectedZone(zone);
		zoneBean.getUpdatedZone().setName("New Name");
		zoneBean.updateZone();

		zone.getStallList().get(0);

		// Stalls Zone name is equal to the new Zone name
		assertEquals(stall.getZone(), "New Name");

	}

	@Test
	public void testDeleteZone() {

		Zone zone = zoneBean.getZoneList().get(0);
		zoneBean.setSelectedZone(zone);

		int zoneCount = zoneBean.getZoneList().size();

		assertEquals(zoneCount, beforeZoneListSize);

		zoneBean.removeZone();

		zoneCount = zoneBean.getZoneList().size();

		assertEquals(zoneCount, beforeZoneListSize - 1);

	}

	@Test
	public void testDeleteZoneWithBookedStall() {

		// Get Zone
		Zone zone = zoneBean.getZoneList().get(0);

		// Create Stall
		Stall s1 = new Stall("Large", "Fresh Produce");
		s1.assignVendor("Ethan Cole");
		// Set booked
		s1.setAvailable(false);
		s1.setPrice(20.0);

		// Add Stall
		zone.addStall(s1);

		// Get count of zones
		int zoneCount = zoneBean.getZoneList().size();

		// Set zone and remove zone
		zoneBean.setSelectedZone(zone);
		zoneBean.removeZone();

		// Unchanged as the zone cannot be removed with a booked stall.
		assertEquals(zoneCount, beforeZoneListSize);

	}

	@Test
	public void testDeleteZoneNoSelection() {

		// Zone zone = zoneBean.getZoneList().get(0);

		int zoneCount = zoneBean.getZoneList().size();

		assertEquals(zoneCount, beforeZoneListSize);

		zoneBean.removeZone();

		zoneCount = zoneBean.getZoneList().size();

		// No change because no selection was made
		assertEquals(zoneCount, beforeZoneListSize);

	}

	@Test
	public void testDeleteZoneSelectedZoneNull() {

		int zoneCount = zoneBean.getZoneList().size();

		assertEquals(zoneCount, beforeZoneListSize);

		// Set selection to null
		zoneBean.setSelectedZone(null);
		zoneBean.removeZone();

		zoneCount = zoneBean.getZoneList().size();

		// No change because no selection was made
		assertEquals(zoneCount, beforeZoneListSize);

	}

	@Test
	public void testGetNumStalls() {

		// Get Zones
		Zone zone1 = zoneBean.getZoneList().get(0);
		Zone zone2 = zoneBean.getZoneList().get(1);

		// Add and book stall
		Stall stall1 = new Stall("Large", zone1.getName());
		stall1.assignVendor("Vendor 1");

		Stall stall2 = new Stall("Small", zone2.getName());
		stall2.assignVendor("Vendor 2");

		// Add Stalls to zone
		zone1.addStall(stall1);
		zone2.addStall(stall2);

		int stallCount = zoneBean.getNumStalls();

		assertEquals(2, stallCount);

	}

	@Test
	public void testGetBookedStalls() {

		// Get Zones
		Zone zone1 = zoneBean.getZoneList().get(0);
		Zone zone2 = zoneBean.getZoneList().get(1);

		// Add and book stall
		Stall stall1 = new Stall("Large", zone1.getName());
		stall1.assignVendor("Vendor 1");

		Stall stall2 = new Stall("Small", zone2.getName());
		stall2.assignVendor("Vendor 2");

		// Add Stalls to zone
		zone1.addStall(stall1);
		zone2.addStall(stall2);

		// Check results is equal to 2
		assertEquals(2, zoneBean.getBookedStalls());

	}
	
	@Test
	public void testSetSelectedDayName() {
		
		Zone zone = zoneBean.getZoneList().get(0);
		
		zoneBean.setSelectedZone(zone);
		
		// Ensure blank before test
		assertEquals(zoneBean.getSelectedDay().getName(), "");
		
		// Set Friday to be the day to select
		String day = "Friday";
		
		//Call Function
		zoneBean.setSelectedDayName(day);
		
		// Check that selected day's name equals what was given
		assertEquals(zoneBean.getSelectedDay().getName(), day);
		
		
	}
	
	@Test
	public void testUpdateTimetableDay() {
		
		Zone zone = zoneBean.getZoneList().get(0);
		
		zoneBean.setSelectedZone(zone);
		
		// Create day object as our selected day.
		Day selectedDay = new Day();
		
		// Set day time
		selectedDay.setName("Friday");
		selectedDay.setStart(LocalTime.of(15, 15));
		selectedDay.setEnd(LocalTime.of(21, 42));
		
		// Set zonebean's selected day
		zoneBean.setSelectedDay(selectedDay);
		
		// Check time before, enusre its the default
		assertEquals(zone.getTimetable().getSchedule().get(4).getStart(), LocalTime.of(6, 00));
		
		// call updateTimetableDay
		zoneBean.updateTimetableDay();
		
		// check if friday's time has changed
		assertEquals(zone.getTimetable().getSchedule().get(4).getStart(), LocalTime.of(15, 15));
		
		
	}

}
