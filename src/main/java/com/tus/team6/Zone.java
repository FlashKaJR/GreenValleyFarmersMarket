package com.tus.team6;

import java.util.ArrayList;

public class Zone {
	String name;
	int numStalls;
	int maxCapacity;
	public String imageFileName;
	private Timetable timetable;

	ArrayList<Stall> stallList;

	public Zone() {
		this.timetable = new Timetable();
		this.stallList = new ArrayList<Stall>();
		this.name = "";
		this.numStalls = 0;
		this.maxCapacity = 0;
	}

	public Zone(String name, int maxCapacity) {
		this.timetable = new Timetable();
		this.stallList = new ArrayList<Stall>();
		this.name = name;
		this.numStalls = 0;
		this.maxCapacity = maxCapacity;
		this.imageFileName = generateImageName(name);
	}

	private String generateImageName(String name) {
		return name.replaceAll(" ", "-").toLowerCase() + ".webp";
	}

	public String getImageFileName() {
		return imageFileName;
	}

	public void setImageFileName(String imageFileName) {
		this.imageFileName = imageFileName;
	}

	public String getImageFileNameOrDefault() {
		if (imageFileName == null || imageFileName.trim().isEmpty()) {
			return "default-zone.png";
		}
		return imageFileName;
	}


	// Add Stalls
	public void addStall(Stall stall) {

		stallList.add(stall);
		numStalls++;
	}

	// Remove Stalls
	public void delStall(Stall stall) {
		stallList.remove(stall);
		numStalls--;
	}
	

	// Getters Setters
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getNumStalls() {
		return numStalls;
	}

	public void setNumStalls(int numStalls) {
		this.numStalls = numStalls;
	}

	public int getMaxCapacity() {
		return maxCapacity;
	}

	public void setMaxCapacity(int maxCapacity) {
		this.maxCapacity = maxCapacity;
	}

	public ArrayList<Stall> getStallList() {
		return stallList;
	}

	public void setStallList(ArrayList<Stall> stallList) {
		this.stallList = stallList;
	}

	public int getBookedStalls() {
		
		int total = 0;
		
		for (Stall stall : this.stallList) {
			System.out.println("for loop");
			if (!stall.isAvailable()) {
				System.out.println("Available");
				total += 1;
			}
			else {
				System.out.println("Not available");
			}
		}
		System.out.println(this.name);
		System.out.println(total);
		return total;
	}

	public Timetable getTimetable() {
		return timetable;
	}

	public void setTimetable(Timetable timetable) {
		this.timetable = timetable;
	}

	@Override
	public String toString() {
		return "Zone [name=" + name + ", numStalls=" + numStalls + ", stallList=" + stallList + "]";
	}

}
