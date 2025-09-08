package com.tus.team6;

import java.util.ArrayList;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ApplicationScoped;
import javax.faces.bean.ManagedBean;
import javax.faces.context.FacesContext;

@ManagedBean
@ApplicationScoped
public class ZoneBean {

	private ArrayList<Zone> zoneList = new ArrayList<Zone>();
	private Zone newZone = new Zone();
	private Zone updatedZone = new Zone();
	private Zone selectedZone = new Zone();
	private Day selectedDay = new Day();
	
	// For selecting day
	private String selectedDayName = "";

	public ZoneBean() {

	}

	// Function to check if zone already exists in list, accepts zone to ignore (for
	// updating)
	private boolean zoneDuplicateCheck(String zoneName, Zone ignoreZone) {
		for (Zone currentZone : zoneList) {
			if (!currentZone.equals(ignoreZone) && currentZone.name.equalsIgnoreCase(zoneName)) {
				return true;
			}
		}

		return false;
	}

	public void addZone() {

		// Check if zone name is null or blank
		if (newZone.name == null || newZone.name.isBlank()) {
			addMessage(FacesMessage.SEVERITY_ERROR, "Error", "Zone Name Blank");
			newZone = new Zone();
		}
		// Check if the zone is currently in the list already
		else if (zoneDuplicateCheck(newZone.name, null)) {
			addMessage(FacesMessage.SEVERITY_ERROR, "Error", "Zone Already Exists");
			newZone = new Zone();
		} else {
			// Add Zone to Zone list
			addMessage(FacesMessage.SEVERITY_INFO, "Success", "Zone Added");
			zoneList.add(newZone);
			newZone = new Zone();
		}

	}

	public void updateZone() {

		// Check if a Zone is selected
		if (selectedZone == null) {
			addMessage(FacesMessage.SEVERITY_WARN, "Warning", "No Zone Selected");
			updatedZone = new Zone();
		}
		else if (updatedZone == null) {
			addMessage(FacesMessage.SEVERITY_WARN, "Warning", "Updated Zone null");
			updatedZone = new Zone();
		}
		// Check if the name is blank
		else if (updatedZone.name.isBlank()) {
			addMessage(FacesMessage.SEVERITY_ERROR, "Error", "Zone Name Blank");
			updatedZone = new Zone();
		}
		// Check for duplicates, ignore selected Zone
		else if (zoneDuplicateCheck(updatedZone.name, selectedZone)) {
			addMessage(FacesMessage.SEVERITY_ERROR, "Error", "Zone Already Exists");
			updatedZone = new Zone();
		} else {
			for (Zone zone : zoneList) {
				if (zone.name == selectedZone.name) {
					zone.name = updatedZone.name;
					zone.maxCapacity = updatedZone.maxCapacity;
					
					// Update stall zones
					for (Stall stall: zone.stallList) {
						stall.zone = selectedZone.name;
					}
					
					
					addMessage(FacesMessage.SEVERITY_INFO, "Success", "Zone Updated");
					updatedZone = new Zone();
				}
			}
		}
	}
	
	public void updateStall() {

		// Check if a Zone is selected
		if (selectedZone == null) {
			addMessage(FacesMessage.SEVERITY_WARN, "Warning", "No Zone Selected");
			updatedZone = new Zone();
		}
		else if (updatedZone == null) {
			addMessage(FacesMessage.SEVERITY_WARN, "Warning", "Updated Zone null");
			updatedZone = new Zone();
		}
		// Check for duplicates, ignore selected Zone
		else if (zoneDuplicateCheck(updatedZone.name, selectedZone)) {
			addMessage(FacesMessage.SEVERITY_ERROR, "Error", "Zone Already Exists");
			updatedZone = new Zone();
		} else {
			for (Zone zone : zoneList) {
				if (zone.name == selectedZone.name) {
					zone.name = updatedZone.name;
					zone.maxCapacity = updatedZone.maxCapacity;
					
					// Update stall zones
					for (Stall stall: zone.stallList) {
						stall.zone = selectedZone.name;
					}
					
					
					addMessage(FacesMessage.SEVERITY_INFO, "Success", "Stall Updated");
					updatedZone = new Zone();
				}
			}
		}
	}

	public void removeZone() {

		// Check if a Zone is not selected
		if (selectedZone == null) {
			addMessage(FacesMessage.SEVERITY_WARN, "Warning", "No Zone Selected");
		} else {
			
			if (selectedZone.getBookedStalls() > 0) {
				addMessage(FacesMessage.SEVERITY_ERROR, "Error", "Booked stalls within Zone");
			}
			else {
				// Remove Zone
				zoneList.remove(selectedZone);
				addMessage(FacesMessage.SEVERITY_INFO, "Success", "Zone Deleted");
			}
			
		}

	}

	public Zone getNewZone() {
		return newZone;
	}

	public void setNewZone(Zone newZone) {
		this.newZone = newZone;
	}

	public ArrayList<Zone> getZoneList() {
		return zoneList;
	}

	public void setZoneList(ArrayList<Zone> zoneList) {
		this.zoneList = zoneList;
	}

	public Zone getSelectedZone() {
		return selectedZone;
	}

	public int getNumZones() {
		return zoneList.size();
	}

	public int getNumStalls() {
		int total = 0;
		for (Zone zone : zoneList) {
			total += zone.numStalls;
		}

		return total;
	}
	
	public int getBookedStalls() {
		
		int total = 0;
		for (Zone zone : zoneList) {
			for (Stall stall : zone.stallList) {
				if (!stall.isAvailable()) {
					total += 1;
				}
			}
		}

		return total;
		
	}

	public void setSelectedZone(Zone selectedZone) {
		this.selectedZone = selectedZone;

		if (selectedZone != null) {
			this.updatedZone = new Zone();

			this.updatedZone.setName(selectedZone.name);
			this.updatedZone.setMaxCapacity(selectedZone.maxCapacity);
			this.updatedZone.setNumStalls(selectedZone.numStalls);
		}

	}

	// Method to check if Faces context is null, to prevent error in JUnit test
	private void addMessage(FacesMessage.Severity severity, String summary, String detail) {

		FacesContext context = FacesContext.getCurrentInstance();
		if (context != null) {
			context.addMessage(null, new FacesMessage(severity, summary, detail));
		}

	}

	public Zone getUpdatedZone() {
		return updatedZone;
	}

	public void setUpdatedZone(Zone updatedZone) {
		this.updatedZone = updatedZone;
	}

	public Day getSelectedDay() {
		return selectedDay;
	}

	public void setSelectedDay(Day selectedDay) {
        this.selectedDay = selectedDay;
        
    }
	
	public String getSelectedDayName() {
	    return selectedDayName;
	}

	public void setSelectedDayName(String selectedDayName) {
	    this.selectedDayName = selectedDayName;
	    
	    // Check if selected zone is not null and the timetable is not null
	    if (selectedZone != null && selectedZone.getTimetable() != null) {
	    	
	    	// Get the schedule of each day
	        for (Day day : selectedZone.getTimetable().getSchedule()) {
	        	
	        	// If that day matches the name of the selected day
	            if (day.getName().equals(selectedDayName)) {
	            	
	            	// Update the object
	                this.selectedDay = day;
	                
	                break;
	                
	            }
	        }
	    }
	}
	
	public void updateTimetableDay() {
		
		if (selectedDay == null) {
			addMessage(FacesMessage.SEVERITY_WARN, "Warning", "No Day Selected");
			this.selectedDay = new Day();
		}
		else {
			
			for (Zone zone : zoneList) {
				
				if (zone.getName().equals(selectedZone.getName())) {
					
					for (Day day : zone.getTimetable().getSchedule()) {
						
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