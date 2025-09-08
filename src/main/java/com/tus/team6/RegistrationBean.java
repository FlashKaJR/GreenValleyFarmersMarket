package com.tus.team6;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;

import java.io.Serializable;
import com.tus.team6.util.FacesContextWrapper;

@ManagedBean
@SessionScoped
public class RegistrationBean implements Serializable {
	private static final long serialVersionUID = 1L;
	private String firstName;
	private String lastName;
	private String emailAddress;
	private String password;
	private String confPassword;

	public String getConfPassword() {
		return confPassword;
	}

	public void setConfPassword(String confPassword) {
		this.confPassword = confPassword;
	}


	@ManagedProperty(value = "#{facesContextWrapper}")
	private FacesContextWrapper contextWrapper;

	public void setContextWrapper(FacesContextWrapper contextWrapper) {
		this.contextWrapper = contextWrapper;
	}

	public String getFirstName() { 
		return firstName; 
	}

	public void setFirstName(String firstName) { 
		this.firstName = firstName; 
	}

	public String getLastName() { 
		return lastName; 
	}

	public void setLastName(String lastName) { 
		this.lastName = lastName; 
	}

	public String getEmailAddress() { 
		return emailAddress; 
	}
	public void setEmailAddress(String emailAddress) { 
		this.emailAddress = emailAddress; 
	}

	public String getPassword() { 
		return password; 
	}
	public void setPassword(String password) { 
		this.password = password; 
	}
	
	private void addMsg(FacesMessage.Severity sev, String text) {
	    if (contextWrapper != null) {
	        contextWrapper.addMessage(null, new FacesMessage(sev, text, null));
	        return;
	    }
	    FacesContext fc = FacesContext.getCurrentInstance();
	    if (fc != null) {
	        fc.addMessage(null, new FacesMessage(sev, text, null));
	    }
	}


	private boolean validateFields(String firstName, String lastName, String email, String password) {
		if (firstName == null || firstName.isEmpty()
				|| lastName == null || lastName.isEmpty()
				|| email == null || email.isEmpty()
				|| password == null || password.isEmpty()) {
			addMsg(FacesMessage.SEVERITY_ERROR, "Registration failed! Please fill in all fields.");
			return false;
		}
		return true;
	}

	private boolean validateEmail(String email) {
		String emailPattern = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
		if (!email.matches(emailPattern)) {
	        addMsg(FacesMessage.SEVERITY_ERROR, "Please enter a valid email address.");
	        return false;
	    }
		return true;
	}

	private boolean validatePassword(String password, String confPassword) {
		if (password == null || password.length() < 6) {
	        addMsg(FacesMessage.SEVERITY_ERROR, "Password must be at least 6 characters.");
	        return false;
	    }

		boolean hasUpper = false, hasLower = false, hasDigit = false;

		for (char c : password.toCharArray()) {
			if (Character.isUpperCase(c)) 
				hasUpper = true;
			if (Character.isLowerCase(c)) 
				hasLower = true;
			if (Character.isDigit(c)) 
				hasDigit = true;
		}

		if (!hasUpper || !hasLower || !hasDigit) {
	        addMsg(FacesMessage.SEVERITY_ERROR, "Password must include upper and lower case letters and a digit.");
	        return false;
	    }
		
		if(!password.equals(confPassword)) {
			addMsg(FacesMessage.SEVERITY_ERROR, "Passwords do not match");
	        return false;
		}
		return true;
	}

	private boolean isEmailUnique(String email) {
		for (User u : UserBean.getUsersStatic()) {
			if (u.getEmailAddress().equalsIgnoreCase(email)) {
	            addMsg(FacesMessage.SEVERITY_ERROR, "Email already registered. Try another.");
	            return false;
	        }
		}
		return true;
	}


	// Vendor(default) registration
	public String register() {
		//Registration failure
		if (!validateFields(firstName, lastName, emailAddress, password)
				|| !validateEmail(emailAddress)
				|| !validatePassword(password, confPassword)
				|| !isEmailUnique(emailAddress)) {
			return null;
		}

		// Registration success
		UserBean.getUsersStatic().add(new User(firstName, lastName, emailAddress, password, false));

		addMsg(FacesMessage.SEVERITY_INFO, "Registration successful! You can now log in.");
		// Guard for test environment
		FacesContext fc = FacesContext.getCurrentInstance();
		// This is for the flash message
		if (fc != null) {
			// THIS is for the flash message
			fc.getExternalContext().getFlash().setKeepMessages(true);
			// Clear fields
		}

		// Clear fields
		firstName = lastName = emailAddress = password = null;
		return "login.xhtml?faces-redirect=true"; // Go to login page, let the user see the message
	}

}