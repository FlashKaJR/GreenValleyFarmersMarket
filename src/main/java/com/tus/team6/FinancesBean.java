package com.tus.team6;

import javax.faces.bean.ApplicationScoped;
import javax.faces.bean.ManagedBean;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@ManagedBean(name = "financesBean")
@ApplicationScoped
public class FinancesBean{
	private static ArrayList<Transaction> transactionList = new ArrayList<>();

	public FinancesBean() {

	}

	public double revenueForDate(int date) {
		double revenue = 0.0;
		if (transactionList == null) return 0.0;
		LocalDate now = LocalDate.now();
		LocalDate daysAgo = now.minusDays(date);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		for (Transaction transaction : transactionList) {
			try {
				LocalDate txnDate = LocalDate.parse(transaction.getDate(), formatter);
				if (!txnDate.isBefore(daysAgo) && !txnDate.isAfter(now)) {
					revenue += transaction.getAmount();
				}
			} catch (Exception e) {
			}
		}
		return revenue;
	}

	public double getWeeklyRevenue() {
		return revenueForDate(7);
	}

	public double getMonthlyRevenue() {
		return revenueForDate(30);
	}

	public double getHalfYearRevenue() {
		return revenueForDate(182);
	}

	public double getYearlyRevenue() {
		return revenueForDate(365);
	}

	public double getTotalRevenue() {
		double totalRevenue = 0.0;
		for (Transaction transaction : transactionList) {
			totalRevenue += transaction.getAmount();
		}
		return totalRevenue;
	}


	public ArrayList<Transaction> getTransactionList() {
		return transactionList;
	}

	public static ArrayList<Transaction> getTransactionListStatic() {
		if (transactionList == null) {
			transactionList = new ArrayList<Transaction>();
		}
		return transactionList;
	}


	public static class Transaction {
		private int stallId;
		private String email;
		private String date;
		private String description;
		private String size;
		private double amount;
		private String type;		
		private boolean accepted;
		private boolean declined;

		public Transaction(int stallId, String email, String date, String description, String size, double amount, String type, boolean accepted) {
			this.stallId = stallId;
			this.email = email;
			this.date = date;
			this.description = description;
			this.size = size;
			this.amount = amount;
			this.type = type;
			this.accepted = accepted;
			this.declined = false;
		}
		
		public int getStallId() {
			return stallId;
		}

		public String getEmail() {
			return email;
		}

		public String getDate() {
			return date;
		}

		public String getDescription() {
			return description;
		}
		
		public String getSize() {
			return size;
		}

		public double getAmount() {
			return amount;
		}

		public String getType() {
			return type;
		}
		
		public void setAccepted(boolean accepted) {
			this.accepted = accepted;
		}
		
		public void setAmount(double amount) {
			this.amount = amount;
		}

		public boolean getAccepted() {
            return accepted;
        }

		public boolean isDeclined() {
			return declined;
		}

		public void setDeclined(boolean declined) {
			this.declined = declined;
		}
	}
}