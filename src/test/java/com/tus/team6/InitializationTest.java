package com.tus.team6;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class InitializationTest {
	Initialization init;
	ZoneBean zb;
	Advertisements advertisements;
	
    @BeforeEach
    public void setUp() {
        init = new Initialization();
        zb = new ZoneBean();
        init.setZoneBean(zb);
        advertisements = new Advertisements();
        init.setAdvertisements(advertisements);
    }

    @Test
    public void testPostConstruct() {
      Initialization.setInitialized(false);
      init.postConstruct();
      assertEquals(3, zb.getNumZones());
    }
    
    @Test
    public void testPostConstructInitialized() {
      init.postConstruct();
      Initialization init1 = new Initialization();
      ZoneBean zb1 = new ZoneBean();
      init1.setZoneBean(zb1);
      Advertisements advertisements1 = new Advertisements();
      init1.setAdvertisements(advertisements1);
      init1.postConstruct();
      assertEquals(0, zb1.getNumZones());
    }
    
    @Test
    public void testGetAdvertisements() {
		init.postConstruct();
		assertEquals(advertisements, init.getAdvertisements());
    }
    
    @Test
    public void testGetZoneBean() {
    	init.postConstruct();
    	assertEquals(zb, init.getZoneBean());
    }
}
