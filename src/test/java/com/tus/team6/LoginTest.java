package com.tus.team6;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;
import com.tus.team6.Login;

public class LoginTest {

	private Login login;

	@BeforeEach
	public void setUp() {
		login = new Login();

		UserBean.getUsersStatic().clear();
		UserBean.getUsersStatic().add(new User("Vendor", "One", "vendor@example.com", "Password123", false));
		UserBean.getUsersStatic().add(new User("Admin", "One", "admin@example.com", "Password123", true));
	}

	@Test
	public void testSuccessfulVendorLogin() {
		login.setEmail("vendor@example.com");
		login.setPassword("Password123");

		String result = login.validateLogin();
		assertEquals("vendorDashboard.xhtml?faces-redirect=true", result);
	}

	@Test
	public void testSuccessfulAdminLogin() {
		login.setEmail("admin@example.com");
		login.setPassword("Password123");

		String result = login.validateLogin();
		assertEquals("/adminDashboard.xhtml?faces-redirect=true", result);
	}

	@Test
	public void loginWithEmptyEmail() {
		login.setEmail("");
		login.setPassword("Password123");

		String result = login.validateLogin();
		assertNull(result);
	}
	@Test
	public void loginWithEmptyPassword() {
		login.setEmail("vendor@example.com");
		login.setPassword("");

		String result = login.validateLogin();
		assertNull(result);
	}

	@Test
	public void loginWithWrongPassword() {
		login.setEmail("admin@example.com");
		login.setPassword("wrongPassword");

		String result = login.validateLogin();
		assertNull(result);

	}

	@Test
	public void testLogout() {
	    Login session = new Login();

	    session.setCurrentUser(new User());
	    session.setEmail("user@example.com");
	    session.setPassword("securePass");

	    String result = session.logout();

	    assertNull(session.getCurrentUser());
	    assertNull(session.getEmail());
	    assertNull(session.getPassword());
	    assertEquals("login.xhtml?faces-redirect=true", result);
	}
	
	@Test
	public void testLoginConstructor() {
	    String email = "test@example.com";
	    String password = "securePassword";

	    Login login = new Login(email, password);

	    assertEquals(email, login.getEmail());
	    assertEquals(password, login.getPassword());
	    assertNotNull(login.getContextWrapper());
	}
	
}

