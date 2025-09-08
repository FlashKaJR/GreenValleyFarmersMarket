package com.tus.team6;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UserBeanTest {

    private UserBean userBean;
    private User user1;
    private User user2;

    @BeforeEach
    void setUp() {
        // Reset static users before each test
        UserBean.getUsersStatic().clear();

        userBean = new UserBean();

        user1 = new User("John", "Doe", "john@example.com", "pass", false);
        user2 = new User("Jane", "Smith", "jane@example.com", "pass", true);

        UserBean.getUsersStatic().add(user1);
        UserBean.getUsersStatic().add(user2);
    }

    @Test
    void testGetTotalUsers() {
        assertEquals(2, userBean.getTotalUsers());
    }

    @Test
    void testGetAdminTotal() {
        assertEquals(1, userBean.getAdminTotal());
    }

    @Test
    void testGetVendorTotal() {
        assertEquals(1, userBean.getVendorTotal());
    }

    @Test
    void testDeleteUser() {
        userBean.deleteUser(user1);
        assertEquals(1, userBean.getTotalUsers());
        assertFalse(UserBean.getUsersStatic().contains(user1));
    }

    @Test
    void testSetSelectedUserCopiesFields() {
        userBean.setSelectedUser(user2);
        assertEquals(user2.getFirstName(), userBean.getUpdatedUser().getFirstName());
        assertEquals(user2.getLastName(), userBean.getUpdatedUser().getLastName());
        assertEquals(user2.getIsAdmin(), userBean.getUpdatedUser().getIsAdmin());
    }

    @Test
    void testUpdateUserWithValidData() {
        // select user1 and update it
        userBean.setSelectedUser(user1);
        User updated = new User("Mike", "Johnson", "john@example.com", "pass", false);
        userBean.setUpdatedUser(updated);

        userBean.updateUser();

        assertEquals("Mike", user1.getFirstName());
        assertEquals("Johnson", user1.getLastName());
    }

    @Test
    void testUpdateUserWithBlankFirstName() {
        userBean.setSelectedUser(user1);
        User updated = new User("", "Johnson", "john@example.com", "pass", false);
        userBean.setUpdatedUser(updated);

        userBean.updateUser();

        // Should not update because first name is blank
        assertEquals("John", user1.getFirstName());
    }

    @Test
    void testRemoveUserRemovesFromList() {
        userBean.setSelectedUser(user1);
        userBean.removeUser();

        assertFalse(UserBean.getUsersStatic().contains(user1));
    }
    
    @Test
    void testPromoteVendorToAdminResetsStalls() {
      
    	Product product = new Product("Apple", 10.0, "sh");
    	ArrayList<Product> p = new ArrayList<>();
    	p.add(product);
        User vendor = new User("Alice", "Vendor", "alice@example.com", "pass", false);
        Stall stall1 = new Stall();
        Stall stall2 = new Stall();
        stall1.setVendorName("Alice");
        stall1.setAvailable(false);
        stall1.setDescription("stall description");
        stall1.setProduct(p);
        
        ArrayList<Stall> stalls = new ArrayList<>();
        stalls.add(stall1);
        stalls.add(stall2);
        vendor.setVendorStalls(stalls);

        UserBean.getUsersStatic().add(vendor);

        userBean.setSelectedUser(vendor);

        
        User updated = new User("AliceUpdated", "VendorUpdated", "alice@example.com", "pass", true);
        userBean.setUpdatedUser(updated);

      
        userBean.updateUser();

  
        assertTrue(vendor.getIsAdmin());

     
        assertEquals("AliceUpdated", vendor.getFirstName());
        assertEquals("VendorUpdated", vendor.getLastName());

        
        for (Stall s : vendor.getVendorStalls()) {
            assertTrue(s.isAvailable());
            assertNull(s.getDescription());
            assertEquals("None", s.getVendorName());
            assertTrue(s.getProduct().isEmpty());
        }
    }
    
    @Test
    void testRemoveVendorUserResetsStallsAndRemovesUser() {
    	
    	Product product = new Product("Apple", 10.0, "sh");
    	ArrayList<Product> p = new ArrayList<>();
    	p.add(product);
        User vendor = new User("Bob", "Vendor", "bob@example.com", "pass", false);
        Stall stall = new Stall();
        stall.setVendorName("Alice");
        stall.setAvailable(false);
        stall.setDescription("stall description");
        stall.setProduct(p);

        ArrayList<Stall> stalls = new ArrayList<>();
        stalls.add(stall);
        vendor.setVendorStalls(stalls);

        UserBean.getUsersStatic().add(vendor);
        userBean.setSelectedUser(vendor);

        userBean.removeUser();

       
        assertFalse(UserBean.getUsersStatic().contains(vendor));

  
        assertTrue(stall.isAvailable());
        assertNull(stall.getDescription());
        assertEquals("None", stall.getVendorName());
        assertTrue(stall.getProduct().isEmpty());
    }
    
    @Test
    void testRemoveCurrentUserNotAllowed() {
        User current = new User("Eve", "Admin", "eve@example.com", "pass", true);
        UserBean.getUsersStatic().add(current);

        Login login = new Login();
        login.setCurrentUser(current);
        userBean.setLogin(login);

        userBean.setSelectedUser(current);

        userBean.removeUser();

    
        assertTrue(UserBean.getUsersStatic().contains(current));
    }



}
