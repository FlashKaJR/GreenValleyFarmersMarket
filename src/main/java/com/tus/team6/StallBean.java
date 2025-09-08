package com.tus.team6;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.file.UploadedFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.UUID;

@ManagedBean(name = "stallBean")
@ViewScoped
public class StallBean implements Serializable {
	private static final long serialVersionUID = 1L;

	@ManagedProperty(value = "#{zoneBean}")
	private ZoneBean zoneBean;

	private Zone selectedZone;
	private Stall selectedStall;

	private String zoneName;
	private String vendorName;
	private String statusMessage;
	private Stall newStall = new Stall();

	// Storing day
	private Day selectedDay = new Day();
	private String selectedDayName = "";

	private ArrayList<Stall> selectedZoneStalls = new ArrayList<Stall>();

	// for storing new stall attributes
	private String stallSize;
	private String selectedZoneName;

	@ManagedProperty("#{login}") // inject loginBean
	private Login login;

	// getter & setter for loginBean
	public Login getLogin() {
		return login;
	}

	public void setLogin(Login loginBean) {
		this.login = loginBean;
	}

	public String getStatusMessage() {
		return statusMessage;
	}

	public void setStatusMessage(String statusMessage) {
		this.statusMessage = statusMessage;
	}

	public boolean isOwner() {
		if (login.getCurrentUser() == null || selectedStall == null) {
			return false;
		}
		ArrayList<Stall> vendorStalls = login.getCurrentUser().getVendorStalls();
		for (Stall s : vendorStalls) {
			if (s.getVendorName().equals(selectedStall.getVendorName())) {
				return true;
			}
		}
		return false;
	}

	@PostConstruct
	public void init() {
		FacesContext context = FacesContext.getCurrentInstance();
		if (context != null) {
			zoneName = context.getExternalContext().getRequestParameterMap().get("zoneName");
			String stallIdParam = context.getExternalContext().getRequestParameterMap().get("stallId");

			if (zoneBean != null) {
				if (zoneName != null) {
					for (Zone zone : zoneBean.getZoneList()) {
						if (zoneName.equalsIgnoreCase(zone.getName())) {
							selectedZone = zone;
							break;
						}
					}
				}

				if (stallIdParam != null) {
					try {
						int stallId = Integer.parseInt(stallIdParam);
						for (Zone zone : zoneBean.getZoneList()) {
							for (Stall stall : zone.getStallList()) {
								if (stall.getStallID() == stallId) {
									selectedStall = stall;
									selectedZone = zone;
									break;
								}
							}
							if (selectedStall != null) break;
						}
					} catch (NumberFormatException e) {
						// invalid stallId parameter, ignore
					}
				}
			}
		} else {
			if (zoneBean != null && zoneName != null) {
				for (Zone zone : zoneBean.getZoneList()) {
					if (zoneName.equalsIgnoreCase(zone.getName())) {
						selectedZone = zone;
						break;
					}
				}
				if (selectedZone != null && vendorName != null) {
					for (Stall stall : selectedZone.getStallList()) {
						if (vendorName.equals(stall.getVendorName())) {
							selectedStall = stall;
							break;
						}
					}
				}
			}
		}
		// Prefill the fields with current data
		if (selectedStall != null && (newStall.getVendorName() == null || newStall.getVendorName().isEmpty())) {
			newStall.setVendorName(selectedStall.getVendorName());
			newStall.setDescription(selectedStall.getDescription());
			newStall.setYTLink(selectedStall.getYTLink());
		}
	}

	// ==for stall management==
	public String getSelectedZoneName() {
		return selectedZoneName;
	}

	public void setSelectedZoneName(String selectedZoneName) {
		this.selectedZoneName = selectedZoneName;
	}

	public String getStallSize() {
		return stallSize;
	}

	public void setStallSize(String stallSize) {
		this.stallSize = stallSize;
	}

	// choose selected zone based on name for stalls
	public ArrayList<Stall> getSelectedZoneStalls() {
		if (selectedZoneName == null || selectedZoneName.isEmpty()) {
			return new ArrayList<>();
		}
		for (Zone z : zoneBean.getZoneList()) {
			if (z.getName().equals(selectedZoneName)) {
				selectedZoneStalls = z.getStallList();
				return selectedZoneStalls;
			}
		}

		return new ArrayList<>();
	}

	// add new stall
	public void addStall() {
		if (selectedZoneName == null || selectedZoneName.isEmpty()) {
			addMessage(FacesMessage.SEVERITY_ERROR, "Error", "Choose a zone first.");
			return;
		}

		// Set selectedZone from name
		for (Zone z : zoneBean.getZoneList()) {
			if (z.getName().equals(selectedZoneName)) {
				selectedZone = z;
				break;
			}
		}
		if (selectedZone == null)
			return;

		if (selectedZone.maxCapacity <= selectedZone.getStallList().size()) {

			addMessage(FacesMessage.SEVERITY_ERROR, "Error", "Zone Capacity Reached");

		} else {
			Stall stall = new Stall(stallSize, selectedZoneName);
			selectedZone.addStall(stall);
		}
		stallSize = "";
	}

	// update stall
	public void editStall(Stall stall) {
		if (stall.isAvailable() == true) {
			stall.setCanEdit(true);
		} else {
			addMessage(FacesMessage.SEVERITY_ERROR, "Error", "This stall is currently reserved, can not be edited");
		}
	}

	public void saveAction() {
		for (Zone z : zoneBean.getZoneList()) {
			if (z.getName().equals(selectedZoneName)) {
				selectedZone = z;
				break;
			}
		}
		if (selectedZone == null)
			return;

		ArrayList<Stall> selectedStalls = getSelectedZoneStalls();
		for (Stall stall : selectedStalls) {
			if (stall.getVendorName().isEmpty()) {
				addMessage(FacesMessage.SEVERITY_ERROR, "Error", "Stall Name can not be empty");
				return;
			} else {
				stall.setCanEdit(false);
			}
		}
	}

	// Delete stall
	public void deleteStall() {
		
		if (selectedStall.isAvailable() == true) {

			getSelectedZoneStalls().remove(selectedStall);
			for (Zone z : zoneBean.getZoneList()) {
				if (z.getName().equals(selectedZoneName)) {
					selectedZone = z;
					break;
				}
			}
			selectedZone.delStall(selectedStall);
			addMessage(FacesMessage.SEVERITY_INFO, "Success", "Stall Deleted");
		} else {
			addMessage(FacesMessage.SEVERITY_ERROR, "Error", "This stall is currently reserved, can not be deleted.");
		}

	}

	public Zone getSelectedZone() {
		return selectedZone;
	}

	public void setSelectedZone(Zone selectedZone) {
		this.selectedZone = selectedZone;
	}

	public Stall getSelectedStall() {
		return selectedStall;
	}

	public void setSelectedStall(Stall selectedStall) {
		this.selectedStall = selectedStall;
		
		this.newStall = new Stall();
		
		this.newStall = this.selectedStall;
		
		
	}

	public ZoneBean getZoneBean() {
		return zoneBean;
	}

	public void setZoneBean(ZoneBean zoneBean) {
		this.zoneBean = zoneBean;
	}

	public String getZoneName() {
		return zoneName;
	}

	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	public ArrayList<Stall> getStallsByVendor(String vendorName) {

		ArrayList<Stall> stalls = new ArrayList<Stall>();

		for (Zone zone : zoneBean.getZoneList()) {

			for (Stall stall : zone.getStallList()) {

				if (stall.vendorName.equals(vendorName)) {
					stalls.add(stall);
				}

			}

		}

		return stalls;

	}
	//Upload Image as stall Cover picture
	public void handleFileUpload(FileUploadEvent event) {
		UploadedFile uploadedFile = event.getFile();
		if (uploadedFile != null && selectedStall != null) {
			try (InputStream input = uploadedFile.getInputStream()) {
				String uniqueFileName = UUID.randomUUID().toString() + "_" + uploadedFile.getFileName();
				File folder = new File(FacesContext.getCurrentInstance().getExternalContext()
						.getRealPath("/resources/images/stalls/"));
				if (!folder.exists())
					folder.mkdirs();
				File targetFile = new File(folder, uniqueFileName);
				Files.copy(input, targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
				selectedStall.setImagePath("resources/images/stalls/" + uniqueFileName);
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	public Stall getNewStall() {
		return newStall;
	}

	public void setNewStall(Stall newStall) {
		this.newStall = newStall;
	}

	public String updateStall() {
		try {
			selectedStall.setVendorName(newStall.getVendorName());
			selectedStall.setDescription(newStall.getDescription());
			// Youtube implementation
			String ytLink = newStall.getYTLink();
			if (ytLink != null && !ytLink.trim().isEmpty()) {
				ytLink = ytLink.trim();
				if (ytLink.startsWith("https://www.youtube.com/watch?v=")) {
					String videoId = ytLink.substring(ytLink.indexOf("v=") + 2);
					int ampIndex = videoId.indexOf('&');
					if (ampIndex != -1) {
						videoId = videoId.substring(0, ampIndex);
					}
					ytLink = "https://www.youtube.com/embed/" + videoId;
				} else if (ytLink.startsWith("https://youtu.be/")) {
					String videoId = ytLink.substring("https://youtu.be/".length());
					int paramIndex = videoId.indexOf('?');
					if (paramIndex != -1) {
						videoId = videoId.substring(0, paramIndex);
					}
					ytLink = "https://www.youtube.com/embed/" + videoId;
				}
				// Only set if valid embed link
				if (ytLink.startsWith("https://www.youtube.com/embed/")) {
					newStall.setYTLink(ytLink);
					selectedStall.setYTLink(ytLink);
				} else {
					statusMessage = "update failed";
					return statusMessage;
				}
			} else {
				newStall.setYTLink("");
				selectedStall.setYTLink("");
			}
			for(Stall currentUserVendorStall: login.getCurrentUser().getVendorStalls() ) {
				if(currentUserVendorStall.getStallID()==selectedStall.getStallID()) {
					currentUserVendorStall.setVendorName(newStall.getVendorName());
					currentUserVendorStall.setDescription(newStall.getDescription());
					currentUserVendorStall.setYTLink(newStall.getYTLink());
				}
			}
			// Update vendorName for navigation
			this.vendorName = newStall.getVendorName();
			statusMessage = "stall updated successfully";
		} catch (Exception e) {
			statusMessage = "update failed";
		}
		return statusMessage;
	}

	public int getStallCount() {

		int stallCount = 0;

		for (Zone zone : zoneBean.getZoneList()) {

			stallCount += zone.getStallList().size();

		}
		return stallCount;

	}

	// Method to check if Faces context is null, to prevent error in JUnit test
	private void addMessage(FacesMessage.Severity severity, String summary, String detail) {

		FacesContext context = FacesContext.getCurrentInstance();
		if (context != null) {
			context.addMessage(null, new FacesMessage(severity, summary, detail));
		}

	}

	public Day getSelectedDay() {
		return selectedDay;
	}

	public void setSelectedDay(Day selectedDay) {
		this.selectedDay = selectedDay;
	}

	public void updateTimetableDay() {

		if (selectedDay == null) {
			addMessage(FacesMessage.SEVERITY_WARN, "Warning", "No Day Selected");
			this.selectedDay = new Day();
		}
		if (selectedStall == null) {
			addMessage(FacesMessage.SEVERITY_WARN, "Warning", "No Stall Selected");
			this.selectedDay = new Day();

		} else {
			for (Zone zone : zoneBean.getZoneList()) {
				for (Stall stall: zone.getStallList()) {
					if (stall.getStallID() == selectedStall.getStallID()) {
						for (Day day : stall.getTimetable().getSchedule()) {
							if (day.getName().equals(selectedDay.getName())) {
								day.setStart(selectedDay.getStart());
								day.setEnd(selectedDay.getEnd());
							}
						}
						addMessage(FacesMessage.SEVERITY_INFO, "Success", "Timetable Updated");
						this.selectedDay = new Day();
						this.selectedDayName = "";
					}
				}
			}
		}
	}

	// Function to update selectedDay
	public void onDayChange() {
		if (selectedDayName != null && !selectedDayName.isEmpty() && selectedStall != null) {
			for (Day day : selectedStall.getTimetable().getSchedule()) {
				if (day.getName().equals(selectedDayName)) {
					selectedDay = day;
					break;
				}
			}
		}
	}

	public String getSelectedDayName() {
		return selectedDayName;
	}

	public void setSelectedDayName(String selectedDayName) {
		this.selectedDayName = selectedDayName;
	}

}