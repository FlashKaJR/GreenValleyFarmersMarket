package com.tus.team6;

import java.io.Serializable;
import java.util.ArrayList;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;

@ManagedBean(name = "userBean")
@SessionScoped
public class UserBean implements Serializable {
	private static final long serialVersionUID = 1L;
	private static ArrayList<User> users = new ArrayList<>();

	private User updatedUser = new User();
	private User selectedUser = new User();

	@ManagedProperty(value = "#{login}")
	private Login login = new Login();

	public UserBean() {}

	public Login getLogin() {
		return login;
	}

	public void setLogin(Login login) {
		this.login = login;
	}

	// Method to check if Faces context is null, to prevent error in JUnit test
	private void addMessage(FacesMessage.Severity severity, String summary, String detail) {

		FacesContext context = FacesContext.getCurrentInstance();
		if (context != null) {
			context.addMessage(null, new FacesMessage(severity, summary, detail));
		}

	}

	public ArrayList<User> getUsers() {
		return users;
	}

	public User getSelectedUser() {
		return selectedUser;
	}

	public void setUpdatedUser(User updatedUser) {
		this.updatedUser = updatedUser;

	}

	//Delete
	public String deleteUser(User user) {
		users.remove(user);
		return null;
	}

	public static ArrayList<User> getUsersStatic() {
		return users;
	}



	public User getUpdatedUser() {
		return updatedUser;
	}


	public void updateUser() {
		ArrayList<Stall> freeStalls = new ArrayList<>();
		if(selectedUser==null) {
			addMessage(FacesMessage.SEVERITY_WARN, "Warning", "No User Selected");
		} else if (updatedUser.getFirstName().isBlank() || updatedUser.getFirstName()== null) {
			addMessage(FacesMessage.SEVERITY_ERROR, "Error", "First Name Blank");
		} else if (updatedUser.getLastName().isBlank() || updatedUser.getLastName() == null) {
			addMessage(FacesMessage.SEVERITY_ERROR, "Error", "Last Name Blank");
		} else if (selectedUser==login.getCurrentUser()){
			addMessage(FacesMessage.SEVERITY_ERROR, "Error", "Cannot update current User");
		} else {
			for (User u: users) {
				
				if(u.getEmailAddress().equalsIgnoreCase(selectedUser.getEmailAddress())) {
					if(!u.getIsAdmin() && updatedUser.getIsAdmin()) {						
						freeStalls=u.getVendorStalls();
						for(Stall c: freeStalls) {
							c.setAvailable(true);
							c.setDescription(null);
							c.setProduct(new ArrayList<Product>());
							c.setVendorName("None");
						}
					}
					u.setFirstName(updatedUser.getFirstName());
					u.setLastName(updatedUser.getLastName());
					u.setIsAdmin(updatedUser.getIsAdmin());

					addMessage(FacesMessage.SEVERITY_INFO, "Success", "User Updated");

				}
			}
		}
	}

	public void removeUser() {
		ArrayList<Stall> freeStalls = new ArrayList<>();
		if(selectedUser ==null) {
			addMessage(FacesMessage.SEVERITY_WARN, "Warning", "No User Selected");
		} else {
			if(selectedUser==login.getCurrentUser()) {
				addMessage(FacesMessage.SEVERITY_ERROR, "Error", "Cannot delete current user");
			}
			else {
				if(!selectedUser.getIsAdmin()) {						
					freeStalls=selectedUser.getVendorStalls();
					for(Stall c: freeStalls) {
						c.setAvailable(true);
						c.setDescription(null);
						c.setProduct(new ArrayList<Product>());
						c.setVendorName("None");
					}
				}
				users.remove(selectedUser);
				addMessage(FacesMessage.SEVERITY_INFO, "Success", "User Deleted");
			}
		}
	}

	public void setSelectedUser(User user) {
		this.selectedUser = user;

		if (selectedUser != null) {

			this.updatedUser.setFirstName(selectedUser.getFirstName());
			this.updatedUser.setLastName(selectedUser.getLastName());
			this.updatedUser.setIsAdmin(selectedUser.getIsAdmin());

		}

	}



	public ArrayList<User> getAllAdmins() {
		ArrayList<User> result = new ArrayList<>();
		for(User u: users) {
			if(u.getIsAdmin()==true) {
				result.add(u);
			}
		}

		return result;
	}

	public int getAdminTotal() {
		return getAllAdmins().size();
	}
	public int getTotalUsers() {
		return users.size();
	}

	public ArrayList<User> getAllVendors() {
		ArrayList<User> result = new ArrayList<>();
		for(User u: users) {
			if(u.getIsAdmin()==false) {
				result.add(u);
			}
		}

		return result;
	}

	public int getVendorTotal() {
		return getAllVendors().size();
	}

}
