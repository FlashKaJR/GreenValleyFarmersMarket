package com.tus.team6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalTime;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TimetableTest {

	Timetable timetable;

	@BeforeEach
	public void init() {
		timetable = new Timetable();
	}

	@Test
	public void testTimeTableDays() {

		String monday = timetable.getSchedule().get(0).getName();
		String tuesday = timetable.getSchedule().get(1).getName();
		String wednesday = timetable.getSchedule().get(2).getName();
		String thurday = timetable.getSchedule().get(3).getName();
		String friday = timetable.getSchedule().get(4).getName();
		String saturday = timetable.getSchedule().get(5).getName();
		String sunday = timetable.getSchedule().get(6).getName();

		assertEquals(monday, "Monday");
		assertEquals(tuesday, "Tuesday");
		assertEquals(wednesday, "Wednesday");
		assertEquals(thurday, "Thursday");
		assertEquals(friday, "Friday");
		assertEquals(saturday, "Saturday");
		assertEquals(sunday, "Sunday");

	}

	@Test
	public void testTimetableTimes() {

		LocalTime mondayStart = timetable.getSchedule().get(0).getStart();
		LocalTime mondayEnd = timetable.getSchedule().get(0).getEnd();

		// Default time is 0 0, 12AM
		assertEquals(mondayStart, LocalTime.of(6, 0));
		assertEquals(mondayEnd, LocalTime.of(20, 0));

	}

	@Test
	public void testUpdateTimetableTimes() {

		// Set start time to half one
		timetable.getSchedule().get(0).setStart(LocalTime.of(13, 30));
		// Set end time to half 6
		timetable.getSchedule().get(0).setEnd(LocalTime.of(18, 30));

		// get days start and end times
		LocalTime mondayStart = timetable.getSchedule().get(0).getStart();
		LocalTime mondayEnd = timetable.getSchedule().get(0).getEnd();

		assertEquals(mondayStart, LocalTime.of(13, 30));
		assertEquals(mondayEnd, LocalTime.of(18, 30));

	}

	@Test
	public void testDayNotClosed() {

		Day monday = timetable.getSchedule().get(0);

		// Set start time to half one
		monday.setStart(LocalTime.of(13, 30));
		// Set end time to half 6
		monday.setEnd(LocalTime.of(18, 30));

		assertEquals(timetable.isClosed(monday), false);

	}
	
	@Test
	public void testDayClosed() {

		Day monday = timetable.getSchedule().get(0);

		// Set start time to half one
		monday.setStart(null);
		// Set end time to half 6
		monday.setEnd(null);

		assertEquals(timetable.isClosed(monday), true);

	}
	
	@Test 
	void testDayClosedNull() {

		assertEquals(timetable.isClosed(null), true);
		
	}
	
	@Test
	void testSetSchedule() {
		
		ArrayList<Day> schedule = new ArrayList<Day>();
		
		// Add 3 days to new schedule
		schedule.add(new Day("Monday"));
        schedule.add(new Day("Tuesday"));
        schedule.add(new Day("Wednesday"));
        
        // set timetable schedule to new schedule
		timetable.setSchedule(schedule);
		
		// Check size of timetables schedule
		assertEquals(timetable.getSchedule().size(), 3);
		
	}
	
	@Test
	void testSpansOf () {
		
		Day day = new Day("Monday", LocalTime.of(12, 30), LocalTime.of(15, 25));
		
		ArrayList<String> list = timetable.spansOf(day);
		
		assertEquals(list.get(0), "12:30 - 15:25");
		
		
	}
	
	@Test
	void testSpanOfNullDay() {
		
		Day day = null;
		
		ArrayList<String> list = timetable.spansOf(day);
		
		assertTrue(list.isEmpty());
		
	}
	
	@Test
	void testSpanOfNullTime() {
		
		Day day = new Day("Monday");
		
		day.setStart(null);
		day.setEnd(null);
		
		ArrayList<String> list = timetable.spansOf(day);
		
		assertTrue(list.isEmpty());
		
	}
	

}
