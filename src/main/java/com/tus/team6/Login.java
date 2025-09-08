package com.tus.team6;

import java.io.Serializable;
import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.tus.team6.util.FacesContextWrapper;

@ManagedBean
@SessionScoped
public class Login implements Serializable {
	private static final long serialVersionUID = 1L;

	private String email;
	private String password;
	private FacesContextWrapper contextWrapper;
	private User currentUser;

	// Default constructor
	public Login() {
		this.contextWrapper = new FacesContextWrapper();
	}

	// Constructor with parameters
	public Login(String email, String password) {
		this.email = email;
		this.password = password;
		this.contextWrapper = new FacesContextWrapper();
	}

	public FacesContextWrapper getContextWrapper() {
		return contextWrapper;
	}

	public void setContextWrapper(FacesContextWrapper contextWrapper) {
		this.contextWrapper = contextWrapper;
	}

	// Getters and setters
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public User getCurrentUser() {
		return currentUser;
	}

	public void setCurrentUser(User currentUser) {
		this.currentUser = currentUser;
	}

	// Validate Login
	public String validateLogin() {
		boolean hasError = false;

		if (email == null || email.trim().isEmpty()) {
			contextWrapper.addMessage("signUpForm:email",
					new FacesMessage(FacesMessage.SEVERITY_ERROR, "Email is required", "Please enter your email."));
			hasError = true;
		} else if (!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
			contextWrapper.addMessage("signUpForm:email",
					new FacesMessage(FacesMessage.SEVERITY_ERROR, "Invalid email format", "Please enter a valid email address."));
			hasError = true;
		}

		if (password == null || password.trim().isEmpty()) {
			contextWrapper.addMessage("signUpForm:password",
					new FacesMessage(FacesMessage.SEVERITY_ERROR, "Password is required", "Please enter your password."));
			hasError = true;
		} else {
			if (password.length() < 6 ||!password.matches(".*[A-Z].*") ||!password.matches(".*[a-zA-Z].*") || !password.matches(".*[0-9].*")) {               
				contextWrapper.addMessage("signUpForm:password",
						new FacesMessage(FacesMessage.SEVERITY_ERROR, "Weak password",
								"Password must be at least 6 characters, contain uppercase letters, and include both letters and numbers."));
				hasError = true;
			}
		}

		if (hasError) {
			return null;
		}

		for (User user : UserBean.getUsersStatic()) {
			if (user.getEmailAddress().equalsIgnoreCase(email) && user.getPassword().equals(password)) {
				currentUser = user;
				return user.getIsAdmin()
						? "/adminDashboard.xhtml?faces-redirect=true"
								: "vendorDashboard.xhtml?faces-redirect=true";
			}
		}

		contextWrapper.addMessage(null,
				new FacesMessage(FacesMessage.SEVERITY_ERROR, "Login Failed", "Invalid email or password."));
		return null;
	}

	//Logout Functionality
	public String logout() {
		performLogoutCleanup();
		contextWrapper.invalidateSession();
		return "login.xhtml?faces-redirect=true";
	}

	void performLogoutCleanup() {
		currentUser = null;
		email = null;
		password = null;
	}

}