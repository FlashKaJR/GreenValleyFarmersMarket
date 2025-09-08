package com.tus.team6;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tus.team6.util.FacesContextWrapper;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class ReservationTest {

    private Reservation reservation;
    private ZoneBean zoneBean;

    // Handy helper for availability assertions (no streams)
    private int countAvailable(ZoneBean zb, String zoneName, String size) {
        int c = 0;
        for (Zone z : zb.getZoneList()) {
            if (z.getName() != null && z.getName().equals(zoneName)) {
                for (Stall s : z.getStallList()) {
                    if (size.equals(s.getStallSize()) && s.isAvailable()) c++;
                }
            }
        }
        return c;
    }

    @BeforeEach
    public void setUp() {
        reservation = new Reservation();
        zoneBean = new ZoneBean();
        reservation.setZoneBean(zoneBean);
        zoneBean.getZoneList().clear();

        // Zone with two "Small" and one "Medium" stalls; all available
        Zone zone = new Zone("Fresh Market", 10);

        Stall s1 = new Stall("Small", "Fresh Market");
        s1.setAvailable(true);
        s1.setPrice(20.00);

        Stall s2 = new Stall("Small", "Fresh Market");
        s2.setAvailable(true);
        s2.setPrice(20.00);

        Stall m1 = new Stall("Medium", "Fresh Market");
        m1.setAvailable(true);
        m1.setPrice(35.50);
        
        Login login = new Login();          
        User user = new User();
        user.setEmailAddress("example@gmail.com");
        user.addStalltoVendorList(s1);
        user.addStalltoVendorList(s2);
        user.addStalltoVendorList(m1);
        UserBean.getUsersStatic().add(user);
        login.setCurrentUser(user);         
        reservation.setLogin(login);
        
        
        

        zone.addStall(s1);
        zone.addStall(s2);
        zone.addStall(m1);

        zoneBean.getZoneList().add(zone);

        // Build the working "availableStalls" list from ZoneBean
        reservation.init();
    }

    // ===== single-selection flow tests =====

    @Test
    public void testGetAvailableZonesReturnsZoneNames() {
        List<String> zones = reservation.getAvailableZones();
        assertEquals(1, zones.size());
        assertEquals("Fresh Market", zones.get(0));
    }

    @Test
    public void testGetAvailableStallSizesReturnsCorrectSizes() {
        reservation.setSelectedZone("Fresh Market");
        List<String> sizes = reservation.getAvailableStallSizes();
        
        assertTrue(sizes.contains("Small"));
        assertTrue(sizes.contains("Medium"));
        assertEquals(2, sizes.size());
    }

    @Test
    public void testSelectedStallReturnsCorrectStall() {
        reservation.setSelectedZone("Fresh Market");
        reservation.setSelectedStallSize("Small");
        Stall result = reservation.selectedStall();
        assertNotNull(result);
        assertEquals("Small", result.getStallSize());
        assertFalse(result.isAvailable()); 
    }



    @Test
    public void testGoToDetailsPageSetsSelectedStall() {
        reservation.setSelectedZone("Fresh Market");
        reservation.setSelectedStallSize("Small");
        String nav = reservation.goToDetailsPage();
        assertEquals("reservationDetails.xhtml?faces-redirect=true", nav);
        assertNotNull(reservation.getSelectedStall());
        assertEquals("Small", reservation.getSelectedStall().getStallSize());
    }


    // ===== New cart behavior tests =====

    @Test
    public void testAddToCartAddsItemWithCorrectPriceAndTotals() {
        reservation.setSelectedZone("Fresh Market");
        reservation.setSelectedStallSize("Small");

        assertTrue(reservation.isCartEmpty());

        reservation.addCurrentSelectionToCart();

        assertFalse(reservation.isCartEmpty());
        assertEquals(1, reservation.getCartItems().size());
        Reservation.CartItem item = reservation.getCartItems().get(0);
        assertEquals("Fresh Market", item.getZone());
        assertEquals("Small", item.getSize());
        assertEquals(20.00, item.getPrice(), 0.0001);

        assertEquals("€20.00", reservation.getCartTotal());
    }

    @Test
    public void testAddToCartBlocksWhenNoSizeSelected() {
        reservation.setSelectedZone("Fresh Market");
        reservation.setSelectedStallSize(null);  // not chosen
        reservation.addCurrentSelectionToCart();
        assertTrue(reservation.isCartEmpty());
    }

    @Test
    public void testAddToCartBlocksWhenPriceZero() {
        // Add a second zone with a zero-price size
        Zone z2 = new Zone("Value Market", 5);
        Stall free = new Stall("Tiny", "Value Market");
        free.setAvailable(true);
        free.setPrice(0.0);
        z2.addStall(free);
        zoneBean.getZoneList().add(z2);
        reservation.refreshAvailableStalls();

        reservation.setSelectedZone("Value Market");
        reservation.setSelectedStallSize("Tiny");
        reservation.addCurrentSelectionToCart();  // blocked by price <= 0
        assertTrue(reservation.isCartEmpty());
    }

    @Test
    public void testUnlimitedAddIsPreventedByRemainingStock() {
        reservation.setSelectedZone("Fresh Market");
        reservation.setSelectedStallSize("Small");

        // Two "Small" available; third add should be blocked
        reservation.addCurrentSelectionToCart(); // 1st
        assertEquals(1, reservation.getCartItems().size());

        reservation.addCurrentSelectionToCart(); // 2nd
        assertEquals(2, reservation.getCartItems().size());

        // Attempt a 3rd add (should not increase)
        reservation.setSelectedStallSize("Small");
        reservation.addCurrentSelectionToCart();
        assertEquals(2, reservation.getCartItems().size(), "Cart should not exceed available stock");
    }

    @Test
    public void testRemoveItemReleasesCapacity() {
        reservation.setSelectedZone("Fresh Market");
        reservation.setSelectedStallSize("Small");

        reservation.addCurrentSelectionToCart(); // 1st
        reservation.addCurrentSelectionToCart(); // 2nd
        assertEquals(2, reservation.getCartItems().size());

        // Remove one
        reservation.removeItemAt(0);
        assertEquals(1, reservation.getCartItems().size());

        // Should be able to add one more Small now
        reservation.setSelectedStallSize("Small");
        reservation.addCurrentSelectionToCart();
        assertEquals(2, reservation.getCartItems().size());
    }

    @Test
    public void testRemainingForSelectedReflectsCart() {
        reservation.setSelectedZone("Fresh Market");
        reservation.setSelectedStallSize("Small");

        assertEquals(2, reservation.getRemainingForSelected());

        reservation.addCurrentSelectionToCart();
        assertEquals(1, reservation.getRemainingForSelected());

        reservation.addCurrentSelectionToCart();
        // After second add, remaining is 0 (selection may be cleared by bean; re-set to check)
        reservation.setSelectedStallSize("Small");
        assertEquals(0, reservation.getRemainingForSelected());
    }

    @Test
    public void testCheckoutAllocatesStallsAndClearsCart() {
        reservation.setSelectedZone("Fresh Market");

        reservation.setSelectedStallSize("Small");
        reservation.addCurrentSelectionToCart(); 
        reservation.addCurrentSelectionToCart(); 

        reservation.setSelectedStallSize("Medium");
        reservation.addCurrentSelectionToCart(); 

        assertEquals(3, reservation.getCartItems().size());

        reservation.confirmCashPaymentForCart();

        assertTrue(reservation.isCashPaymentConfirmed());
        assertEquals(0, reservation.getCartItems().size());
        assertTrue(reservation.getAdminReviewList().size() >= 3);

        // Verify stalls are unavailable after checkout
        assertEquals(0, countAvailable(zoneBean, "Fresh Market", "Small"));
        assertEquals(0, countAvailable(zoneBean, "Fresh Market", "Medium"));
    }

    @Test
    public void testGoToDetailsPageNavigatesWhenCartNotEmpty() {
        reservation.setSelectedZone("Fresh Market");
        reservation.setSelectedStallSize("Medium");
        reservation.addCurrentSelectionToCart();

        String nav = reservation.goToDetailsPage();
        assertEquals("reservationDetails.xhtml?faces-redirect=true", nav);
    }
    
    @Test
    public void testFinalizeCashPayment() {
    	reservation.setSelectedZone("Fresh Market");
		reservation.setSelectedStallSize("Small");
		reservation.addCurrentSelectionToCart();
		
		reservation.setSelectedStall(reservation.selectedStall());
		int reviewSize = reservation.getAdminReviewList().size();
		reservation.confirmCashPaymentForCart();
		assertTrue(reviewSize < reservation.getAdminReviewList().size());
		
		int ID = reservation.getAdminReviewList().get(reservation.getAdminReviewList().size() - 1).getStallID(); 
		String email = reservation.getLogin().getCurrentUser().getEmailAddress();
		reservation.finalizeCashPayment(ID, email);
		assertTrue(reviewSize == reservation.getAdminReviewList().size());
    }
    
    @Test
    public void testFinalizeCashPaymentWithInvalidParameters() {
    	reservation.setSelectedZone("Fresh Market");
		reservation.setSelectedStallSize("Small");
		reservation.addCurrentSelectionToCart();
		
		reservation.setSelectedStall(reservation.selectedStall());
		int reviewSize = reservation.getAdminReviewList().size();
		reservation.confirmCashPaymentForCart();
		assertTrue(reviewSize < reservation.getAdminReviewList().size());
		
		String email = reservation.getLogin().getCurrentUser().getEmailAddress();
		reservation.finalizeCashPayment(99, email);
		assertTrue(reviewSize < reservation.getAdminReviewList().size());
		int ID = reservation.getAdminReviewList().get(0).getStallID(); 
		reservation.finalizeCashPayment(ID, "SampleEmail@gmail.com");
		assertTrue(reviewSize < reservation.getAdminReviewList().size());
		
    }
    
    @Test
    public void testDeclineCashPayment() {
    	reservation.setSelectedZone("Fresh Market");
    	reservation.setSelectedStallSize("Small");
    	reservation.addCurrentSelectionToCart();
    	
    	reservation.setSelectedStall(reservation.selectedStall());
    	int reviewSize = reservation.getAdminReviewList().size();
    	reservation.confirmCashPaymentForCart();
    	assertTrue(reviewSize < reservation.getAdminReviewList().size());
    	
    	int ID = reservation.getAdminReviewList().get(reservation.getAdminReviewList().size() - 1).getStallID(); 
    	String email = reservation.getLogin().getCurrentUser().getEmailAddress();
    	reservation.declineCashPayment(ID, email);
    	assertTrue(reviewSize == reservation.getAdminReviewList().size());
    }
    
    @Test
    public void testDeclineCashPaymentWithInvalidParameters() {
    	reservation.setSelectedZone("Fresh Market");
    	reservation.setSelectedStallSize("Small");
    	reservation.addCurrentSelectionToCart();
    	
    	reservation.setSelectedStall(reservation.selectedStall());
    	int reviewSize = reservation.getAdminReviewList().size();
    	reservation.confirmCashPaymentForCart();
    	assertTrue(reviewSize < reservation.getAdminReviewList().size());
    	
    	String email = reservation.getLogin().getCurrentUser().getEmailAddress();
    	reservation.declineCashPayment(99, email);
    	assertTrue(reviewSize < reservation.getAdminReviewList().size());
    	int ID = reservation.getAdminReviewList().get(0).getStallID(); 
    	reservation.declineCashPayment(ID, "SampleEmail@gmail.com");
    	assertTrue(reviewSize < reservation.getAdminReviewList().size());
    	
    }
    
    @Test
    public void testFinalizePayPalPayment() {
    	reservation.setSelectedZone("Fresh Market");
    	reservation.setSelectedStallSize("Small");
    	reservation.addCurrentSelectionToCart();
    	
    	reservation.setSelectedStall(reservation.selectedStall());
    	int userStallSize = reservation.getLogin().getCurrentUser().getVendorStalls().size();
    	reservation.finalizePaypalPayment();
    	assertTrue(userStallSize < reservation.getLogin().getCurrentUser().getVendorStalls().size());
    }
    
    @Test
    public void testResetReservation() {
    	reservation.setSelectedZone("Fresh Market");
		reservation.setSelectedStallSize("Small");
		reservation.addCurrentSelectionToCart();
		
		assertFalse(reservation.isCartEmpty());
		reservation.resetReservation();
		assertTrue(reservation.isCartEmpty());
		assertNull(reservation.getSelectedZone());
		assertNull(reservation.getSelectedStallSize());
		assertNull(reservation.getSelectedStall());
	}
    
    @Test
	public void testLableFor() {
    	reservation.setSelectedZone("Fresh Market");
    	String s = reservation.labelFor("Small");
    	assertEquals("Small (2 left) - €20.00", s);
    }

    @Test
    public void testAvailableStallSizesFiltered() {
		reservation.setSelectedZone("Fresh Market");
		List<String> sizes = reservation.getAvailableStallSizesFiltered();
		
		assertTrue(sizes.contains("Small"));
		assertTrue(sizes.contains("Medium"));
		assertFalse(sizes.contains("Large"));
		assertEquals(2, sizes.size());
	}  
    
    @Test
    public void testSettersAndGetters() {
    	// Zone
    	reservation.setSelectedZone("Fresh Market");
    	assertEquals("Fresh Market", reservation.getSelectedZone());

    	// ContextWrapper
    	reservation.setContextWrapper(new FacesContextWrapper());
    	assertNotNull(reservation.getContextWrapper());
    	
    	// Stall
    	reservation.setStall(new Stall("Small", "Fresh Market"));
    	assertNotNull(reservation.getStall());
    	
    	// StallSize
    	reservation.setStallSize("Small");
    	assertEquals("Small", reservation.getStallSize());
    	
    	// ZoneName
		reservation.setZone("Fresh Market");
		assertEquals("Fresh Market", reservation.getZoneName());
		
		// Price
		reservation.setPrice(20.00);
		assertEquals(20.00, reservation.getPrice(), 0.0001);
		
		// ZoneBean
		reservation.setZoneBean(zoneBean);
		assertNotNull(reservation.getZoneBean());
		
		// AvailableStalls
		reservation.setAvailableStalls(new ArrayList<>());
		assertNotNull(reservation.getAvailableStalls());
		
		// CashPaymentConfirmed
		reservation.setCashPaymentConfirmed(true);
		assertTrue(reservation.isCashPaymentConfirmed());
	}
    
    @Test
    public void testCartItem() {
    	Reservation.CartItem item = new Reservation.CartItem();
    	item.setZone("Fresh Market");
    	item.setSize("Small");
    	item.setPrice(20.00);
    	assertEquals("Fresh Market", item.getZone());
    	assertEquals("Small", item.getSize());
    	assertEquals(20.00, item.getPrice(), 0.0001);

    }
}
