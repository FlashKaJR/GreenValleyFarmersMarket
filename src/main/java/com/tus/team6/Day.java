package com.tus.team6;

import java.time.LocalTime;

public class Day {
	
	private String name;
	private LocalTime start;
	private LocalTime end;
	
	public Day() {
		this.name = "";
		this.start = LocalTime.of(6, 0);
		this.end = LocalTime.of(20, 0);
	}
	
	public Day(String name) {
		this.name = name;
		this.start = LocalTime.of(6, 0);
		this.end = LocalTime.of(20, 0);
	}
	
	public Day(String name, LocalTime start, LocalTime end) {
		this.name = name;
		this.start = start;
		this.end = end;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public LocalTime getStart() {
		return start;
	}

	public void setStart(LocalTime start) {
		this.start = start;
	}

	public LocalTime getEnd() {
		return end;
	}

	public void setEnd(LocalTime end) {
		this.end = end;
	}
	
}
