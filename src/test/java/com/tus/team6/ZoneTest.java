package com.tus.team6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

public class ZoneTest {

		@Test
		public void testZoneCreationWithNameAndCapacity() {
		    Zone zone = new Zone("Fresh Produce", 20);
		    assertEquals("Fresh Produce", zone.getName());
		    assertEquals(0, zone.getNumStalls());
		    assertEquals(20, zone.getMaxCapacity());
		    assertEquals("fresh-produce.webp", zone.getImageFileName());
		}

		@Test
		public void testDefaultZoneCreation() {
		    Zone zone = new Zone();
		    assertEquals("", zone.getName());
		    assertEquals(0, zone.getNumStalls());
		    assertEquals(0, zone.getMaxCapacity());
		    assertNull(zone.getImageFileName());
		}

		@Test
		public void testImageFileNameSetter() {
		    Zone zone = new Zone();
		    zone.setImageFileName("custom-image.webp");
		    assertEquals("custom-image.webp", zone.getImageFileName());
		}
}
