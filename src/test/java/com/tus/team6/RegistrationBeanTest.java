package com.tus.team6;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;


public class RegistrationBeanTest {
	
	private RegistrationBean registrationBean;

	
	@BeforeEach
	public void setUp() {
		registrationBean = new RegistrationBean();
		UserBean.getUsersStatic().clear();
	}
	
	@Test
	public void emptyFields() {
		registrationBean.setFirstName("");
		registrationBean.setLastName("");
		registrationBean.setEmailAddress(null);
		registrationBean.setPassword(" ");
		registrationBean.setConfPassword(" ");
		String result = registrationBean.register();
		assertNull(result);
		
	}
	
	@Test
	public void nullFirstNameNull() {
		registrationBean.setFirstName(null);
		registrationBean.setLastName("Jon");
		registrationBean.setEmailAddress("Jon@email.com");
		registrationBean.setPassword("Abc123");
		registrationBean.setConfPassword("Abc123");
		String result = registrationBean.register();
		assertNull(result);
	}
	
	@Test
	public void lastNameNull() {
	    registrationBean.setFirstName("John");
	    registrationBean.setLastName(null);
	    registrationBean.setEmailAddress("test@example.com");
	    registrationBean.setPassword("password123");
	    registrationBean.setConfPassword("password123");
	    String result = registrationBean.register();
	    assertNull(result);
	}
	
	@Test
	public void emailNull() {
	    registrationBean.setFirstName("John");
	    registrationBean.setLastName("Doe");
	    registrationBean.setEmailAddress(null);
	    registrationBean.setPassword("password123");
	    registrationBean.setConfPassword("password123");
	    String result = registrationBean.register();
	    assertNull(result);
	}
	
	@Test
	public void passwordNull() {
	    registrationBean.setFirstName("John");
	    registrationBean.setLastName("Doe");
	    registrationBean.setEmailAddress("test@example.com");
	    registrationBean.setPassword(null);
	    registrationBean.setConfPassword(null);
	    String result = registrationBean.register();
	    assertNull(result);
	}



	
	@Test
	public void invalidEmail() {
		registrationBean.setFirstName("Tim");
		registrationBean.setLastName("Jon");
		registrationBean.setEmailAddress("timi@email");
		registrationBean.setPassword("Jon123");
		registrationBean.setConfPassword("Jon123");
		String result = registrationBean.register();
		assertNull(result);
	}
	
	@Test
	public void invalidPasswordLength() {
		registrationBean.setFirstName("Tim");
		registrationBean.setLastName("Jon");
		registrationBean.setEmailAddress("timi@email.com");
		registrationBean.setPassword("Jo123");
		registrationBean.setConfPassword("Jo123");
		String result = registrationBean.register();
		assertNull(result);
	}
	
	@Test
	public void invalidPassword() {
		registrationBean.setFirstName("Tim");
		registrationBean.setLastName("Jon");
		registrationBean.setEmailAddress("timi@email.com");
		registrationBean.setPassword("jon123");
		registrationBean.setConfPassword("jon123");
		String result = registrationBean.register();
		assertNull(result);
	}
	
	@Test
	public void registeredEmail() {
		registrationBean.setFirstName("Tim");
		registrationBean.setLastName("Jon");
		registrationBean.setEmailAddress("timi@email.com");
		registrationBean.setPassword("Jon123");
		registrationBean.setConfPassword("Jon123");
		String result = registrationBean.register();
		assertEquals("login.xhtml?faces-redirect=true", result);
		
		registrationBean.setFirstName("Tim");
		registrationBean.setLastName("Jon");
		registrationBean.setEmailAddress("timi@email.com");
		registrationBean.setPassword("Jon123");
		registrationBean.setConfPassword("Jon123");
		String result2 = registrationBean.register();
		assertNull(result2);
	}
	
	@Test
	public void whitespaceFields() {
	    registrationBean.setFirstName("   ");
	    registrationBean.setLastName("   ");
	    registrationBean.setEmailAddress("   ");
	    registrationBean.setPassword("   ");
	    registrationBean.setConfPassword("   ");
	    String result = registrationBean.register();
	    assertNull(result);
	 
	}
	
	@Test
	public void emailCaseInsensitiveDuplicate() {
	    registrationBean.setFirstName("Jane");
	    registrationBean.setLastName("Doe");
	    registrationBean.setEmailAddress("jane@email.com");
	    registrationBean.setPassword("Jane123");
	    registrationBean.setConfPassword("Jane123");
	    // Register the first time
	    String result1 = registrationBean.register();
	    assertEquals("login.xhtml?faces-redirect=true", result1);

	    // Try registering again with uppercase email
	    registrationBean.setFirstName("Jane");
	    registrationBean.setLastName("Doe");
	    registrationBean.setEmailAddress("JANE@email.com"); // different case
	    registrationBean.setPassword("Jane123");
	    registrationBean.setConfPassword("Jane123");
	    String result2 = registrationBean.register();
	    assertNull(result2);
	}

	@Test
	public void passwordsNotMatching() {
		registrationBean.setFirstName("Tim");
		registrationBean.setLastName("Jon");
		registrationBean.setEmailAddress("timi@email.com");
		registrationBean.setPassword("Jon123");
		registrationBean.setConfPassword("Jan123");
		String result = registrationBean.register();
		assertNull(result);
	}
	
	@Test
	public void registrationSucess() {
		registrationBean.setFirstName("Tim");
		registrationBean.setLastName("Jon");
		registrationBean.setEmailAddress("timi@email.com");
		registrationBean.setPassword("Jon123");
		registrationBean.setConfPassword("Jon123");
		String result = registrationBean.register();
		assertEquals("login.xhtml?faces-redirect=true", result);
		
	}
	
	
}
