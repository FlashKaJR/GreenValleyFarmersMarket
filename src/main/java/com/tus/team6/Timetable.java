package com.tus.team6;


import java.time.LocalTime;
import java.util.ArrayList;

public class Timetable {
	
    private ArrayList<Day> schedule;

    public Timetable() {
    	
    	schedule = new ArrayList<Day>();
        
        // Insert day of week and day class
        schedule.add(new Day("Monday"));
        schedule.add(new Day("Tuesday"));
        schedule.add(new Day("Wednesday"));
        schedule.add(new Day("Thursday"));
        schedule.add(new Day("Friday"));
        schedule.add(new Day("Saturday"));
        schedule.add(new Day("Sunday"));
        
    }

	public ArrayList<Day> getSchedule() {
		return schedule;
	}

	public void setSchedule(ArrayList<Day> schedule) {
		this.schedule = schedule;
	}
	
	public boolean isTodayIndex(int zeroBasedIndex) {
	    int todayIdx = java.time.LocalDate.now().getDayOfWeek().getValue() - 1; // MON=0..SUN=6
	    return zeroBasedIndex == todayIdx;
	}
	
	public boolean isClosed(Day day) {
	    if (day == null) 
	    	return true;
	    
	    LocalTime start = day.getStart();
	    LocalTime end = day.getEnd();
	    
	    if (start == null || end == null) 
	    	return true;
	    
	    return start.equals(end);
	}
	
	public ArrayList<String> spansOf(Day day) {
	    ArrayList<String> output = new java.util.ArrayList<String>();
	    
	    if (day == null) 
	    	return output;
	    
	    LocalTime start = day.getStart();
	    LocalTime end = day.getEnd();
	    
	    if (start != null && end != null && !start.equals(end)) {
	    	output.add(format(start) + " - " + format(end));
	    }
	    
	    return output;
	}
	
	private String format(LocalTime time) {
	    if (time == null) 
	    	return "";
	    
	    return time.getHour() + ":" + String.format("%02d", time.getMinute());
	}
	

    


}
