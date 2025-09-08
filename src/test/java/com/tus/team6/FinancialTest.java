package com.tus.team6;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tus.team6.FinancesBean.Transaction;

public class FinancialTest {
	/////////////////////////////////////////////////////////////////////////////////////////////////////////
	// Tests can fail do to the current date, as revenueForDate() is based on the current date of the user.//
	/////////////////////////////////////////////////////////////////////////////////////////////////////////
	
	private FinancesBean financesBean;
	ArrayList<Transaction> transactions;
	@BeforeEach
	public void init() {
		financesBean = new FinancesBean();
		transactions = FinancesBean.getTransactionListStatic();
		transactions.clear();
		
		transactions.add(0, new Transaction(1, "1ex@hotm.com", LocalDate.now().minusDays(390).toString(), "Lenny", "Small", 100.0, "Cash Payment", true));
		transactions.add(0, new Transaction(2, "2ex@hotm.com", LocalDate.now().minusDays(332).toString(), "Bob", "Small", 100.0, "Cash Payment", true));
		transactions.add(0, new Transaction(3, "3ex@hotm.com", LocalDate.now().minusDays(160).toString(), "Ryan", "Small", 100.0, "Cash Payment", true));
		transactions.add(0, new Transaction(4, "4ex@hotm.com", LocalDate.now().minusDays(20).toString(), "Jack", "Small", 100.0, "Cash Payment", true));
		transactions.add(0, new Transaction(5, "5ex@hotm.com", LocalDate.now().minusDays(8).toString(), "Paul", "Large", 100.0, "Cash Payment", true));
		transactions.add(0, new Transaction(6, "6ex@hotm.com", LocalDate.now().minusDays(3).toString(), "John", "Small", 100.0, "Cash Payment", true));
		

	}
	
	@Test
	public void testRevenueForDate() {
		double revenue = financesBean.revenueForDate(10);
		assertEquals(200.0, revenue, 0.01);
		
		revenue = financesBean.revenueForDate(5);
		assertEquals(100.0, revenue, 0.01);
		
		revenue = financesBean.revenueForDate(1);
		assertEquals(0.0, revenue, 0.01);
	}
	
	@Test
	public void testGetWeeklyRevenue() {
		double revenue = financesBean.getWeeklyRevenue();
		assertEquals(100.0, revenue, 0.01);
	}
	
	@Test
	public void testGetMonthlyRevenue() {
		double revenue = financesBean.getMonthlyRevenue();
		assertEquals(300.0, revenue, 0.01);
	}
	
	@Test
	public void testGetHalfYearRevenue() {
		double revenue = financesBean.getHalfYearRevenue();
		assertEquals(400.0, revenue, 0.01);
	}
	
	@Test
	public void testGetYearlyRevenue() {
		double revenue = financesBean.getYearlyRevenue();
		assertEquals(500.0, revenue, 0.01);
	}
	
	@Test
	public void testGetTotalRevenue() {
		double totalRevenue = financesBean.getTotalRevenue();
		assertEquals(600.0, totalRevenue, 0.01);
	}
	
	@Test
	public void testTransactions() {
		
		assertEquals(6, transactions.size());
		assertEquals(LocalDate.now().minusDays(3).toString(), transactions.get(0).getDate());
		assertEquals("Paul", transactions.get(1).getDescription());
		assertEquals("Small", transactions.get(2).getSize());
		assertEquals(100.0, transactions.get(3).getAmount(), 0.01);
		assertEquals("Cash Payment", transactions.get(4).getType());
	}
	
	@Test
	public void testGetTransactionList() {
		ArrayList<Transaction> transactionList = financesBean.getTransactionList();
		assertEquals(6, transactionList.size());

	}
}