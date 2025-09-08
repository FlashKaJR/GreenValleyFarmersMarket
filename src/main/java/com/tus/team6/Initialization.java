package com.tus.team6;

import java.time.LocalTime;
import java.util.ArrayList;
import javax.annotation.PostConstruct;
import javax.faces.bean.ApplicationScoped;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;

import com.tus.team6.Image;

//This class is used to initialize the project it is application scoped and runs only once 
//Initializing Vendor Account, Admin Account, Zones, Stalls & products
//Stalls will be assigned with vendors that have been initialized beforehand
@ManagedBean(eager = true)
@ApplicationScoped
public class Initialization {
    private static boolean initialized = false;
    private final double SMALL_STALL_PRICE = 80.0;
    private final double MEDIUM_STALL_PRICE = 100.0;
    private final double LARGE_STALL_PRICE = 120.0;
    
    FinancesBean financesBean = new FinancesBean();
    UserBean userbean = new UserBean();
    @ManagedProperty(value = "#{zoneBean}")
    private ZoneBean zoneBean;

    @ManagedProperty(value = "#{advertisements}")
    private Advertisements advertisements;

    public void setZoneBean(ZoneBean zoneBean) {
        this.zoneBean = zoneBean;
    }

    public void setAdvertisements(Advertisements advertisements) {
        this.advertisements = advertisements;
    }

    public ZoneBean getZoneBean() {
		return zoneBean;
	}

	public Advertisements getAdvertisements() {
		return advertisements;
	}
	

	public static void setInitialized(boolean initialized) {
		Initialization.initialized = initialized;
	}
	
	public void setTimetable(Stall stall, int day, int startHour, int startMinute, int endHour, int endMinute) {
		stall.getTimetable().getSchedule().get(day).setStart(LocalTime.of(startHour, startMinute));
		stall.getTimetable().getSchedule().get(day).setEnd(LocalTime.of(endHour, endMinute));

	}
	
	public void setTimetable(Stall stall, int day) {
		stall.getTimetable().getSchedule().get(day).setStart(null);
		stall.getTimetable().getSchedule().get(day).setEnd(null);
		
	}

	@PostConstruct
    public void postConstruct() {
        if (!initialized) {
            initialize();
            initialized = true;
        }
    }

	private void initialize() {
		// Initialize Vendor Account
		User user1 = new User("Ethan", "Cole", "example1@gmail.com", "Password123", false);
		User user2 = new User("Sophia", "Bennet", "example2@gmail.com", "Password123", false);
		User user3 = new User("Liam", "Parker", "example3@gmail.com", "Password123", false);
		User user4 = new User("Ava", "Mitchell", "example4@gmail.com", "Password123", false);
		User user5 = new User("Noah", "Hayes", "example5@gmail.com", "Password123", false);
		User user6 = new User("Olivia", "Brooks", "example6@gmail.com", "Password123", false);
		User user7 = new User("Mason", "Carter", "example7@gmail.com", "Password123", false);
		User user8 = new User("Isabella", "Reed", "example8@gmail.com", "Password123", false);
		User user9 = new User("Lucas", "Turner", "example9@gmail.com", "Password123", false);
		User user10 = new User("Mia", "Sullivan", "example10@gmail.com", "Password123", false);
		User user11 = new User("Henry", "Foster", "example11@gmail.com", "Password123", false);
		User user12 = new User("Grace", "Coleman", "example12@gmail.com", "Password123", false);
		//User user13 = new User("Daniel", "Price", "example13@gmail.com", "Password123", false);
		User user13 = new User("Daniel", "Price", "1example@gmail.com", "A123123", false);

		UserBean.getUsersStatic().add(user1);
		UserBean.getUsersStatic().add(user2);
		UserBean.getUsersStatic().add(user3);
		UserBean.getUsersStatic().add(user4);
		UserBean.getUsersStatic().add(user5);
		UserBean.getUsersStatic().add(user6);
		UserBean.getUsersStatic().add(user7);
		UserBean.getUsersStatic().add(user8);
		UserBean.getUsersStatic().add(user9);
		UserBean.getUsersStatic().add(user10);
		UserBean.getUsersStatic().add(user11);
		UserBean.getUsersStatic().add(user12);
		UserBean.getUsersStatic().add(user13);

		
		// Admin account
			
		UserBean.getUsersStatic().add(new User("Emma", "Wilson", "admin@gmail.com", "Password123", true)); 
		UserBean.getUsersStatic().add(new User("Will", "Turner", "example@example.com", "A123123", true)); 
		
		// Initialize Zones
		Zone z1 = new Zone("Fresh Produce", 20);
		Zone z2 = new Zone("Artisan Goods", 25);
		Zone z3 = new Zone("Crafts and Demos", 30);
		
		// Initialize Stalls
		Stall s1 = new Stall("Large", "Fresh Produce");
		s1.assignVendor("Nature's Nook");
		s1.setDescription("Crisp fruits and veggies, fresh from farm to you.");
		s1.setPrice(LARGE_STALL_PRICE);
		s1.setImagePath("resources/uploads/stallimage1.jpg");
		s1.setYTLink("https://www.youtube.com/embed/qn1M8Kyj5WM");
		
		Stall s2 = new Stall("Large", "Fresh Produce");
		s2.assignVendor("The Golden Crust");
		s2.setDescription("Freshly baked loaves paired with rich, creamy cheeses.");
		s2.setPrice(LARGE_STALL_PRICE);
		s2.setImagePath("resources/uploads/stallimage2.webp");
		s2.setYTLink("https://www.youtube.com/embed/-I9WSDWobuw");
		
		Stall s3 = new Stall("Small", "Artisan Goods");
		s3.assignVendor("Glow & Lather");
		s3.setDescription("Handmade soaps and candles, crafted with care.");
		s3.setPrice(SMALL_STALL_PRICE);
		s3.setImagePath("resources/uploads/stallimage3.jpg");
		s3.setYTLink("https://www.youtube.com/embed/qn1M8Kyj5WM");
		
		Stall s4 = new Stall("Small", "Artisan Goods");	
		s4.assignVendor("The Rustic Jewel");
		s4.setDescription("Handcrafted pottery and jewelry, unique and timeless.");
		s4.setPrice(SMALL_STALL_PRICE);
		s4.setImagePath("resources/uploads/stallimage4.jpg");
		s4.setYTLink("https://www.youtube.com/embed/-I9WSDWobuw");
		
		Stall s5 = new Stall("Medium", "Crafts and Demos");
		s5.assignVendor("The Cozy Craft");
		s5.setDescription("Handcrafted wooden toys and knitted wool scarves.");
		s5.setPrice(MEDIUM_STALL_PRICE);
		s5.setImagePath("resources/uploads/stallimage5.jpg");
		s5.setYTLink("https://www.youtube.com/embed/qn1M8Kyj5WM");
		
		Stall s6 = new Stall("Medium", "Crafts and Demos");
		s6.assignVendor("Stitch & Saddle");
		s6.setDescription("Handmade bags and fine leather wallets, built to last.");
		s6.setPrice(MEDIUM_STALL_PRICE);
		s6.setImagePath("resources/uploads/stallimage6.jpeg");
		s6.setYTLink("https://www.youtube.com/embed/-I9WSDWobuw");
		
		Stall s7 = new Stall("Large", "Artisan Goods");
		s7.assignVendor("Nature's Nectar");
		s7.setDescription("Organic honey and fruit jams, naturally sweet.");
		s7.setPrice(LARGE_STALL_PRICE);
		s7.setImagePath("resources/uploads/stallimage7.webp");
		s7.setYTLink("https://www.youtube.com/embed/qn1M8Kyj5WM");
		
		Stall s8 = new Stall("Large", "Artisan Goods");
		s8.assignVendor("The Daily Brew");
		s8.setDescription("Herbal teas and fresh coffee beans, brewed pure.");
		s8.setPrice(LARGE_STALL_PRICE);
		s8.setImagePath("resources/uploads/stallimage8.jpg");
		s8.setYTLink("https://www.youtube.com/embed/-I9WSDWobuw");
		
		Stall s9 = new Stall("Medium", "Crafts and Demos");
		s9.assignVendor("The Scented Flame");
		s9.setDescription("Handmade candles and oils, soothing scents for all.");
		s9.setPrice(MEDIUM_STALL_PRICE);
		s9.setImagePath("resources/uploads/stallimage9.webp");
		s9.setYTLink("https://www.youtube.com/embed/qn1M8Kyj5WM");
		
		Stall s10 = new Stall("Medium", "Crafts and Demos");
		s10.assignVendor("Clay & Crystal");
		s10.setDescription("Ceramic mugs and glass vases, crafted with care.");
		s10.setPrice(MEDIUM_STALL_PRICE);
		s10.setImagePath("resources/uploads/stallimage10.jpg");
		s10.setYTLink("https://www.youtube.com/embed/-I9WSDWobuw");
		
		Stall s11 = new Stall("Large", "Fresh Produce");
		s11.assignVendor("Farmstead Fresh");
		s11.setDescription("Organic veggies and free-range eggs, farm fresh.");
		s11.setPrice(LARGE_STALL_PRICE);
		s11.setImagePath("resources/uploads/stallimage11.jpg");
		s11.setYTLink("https://www.youtube.com/embed/qn1M8Kyj5WM");
		
		Stall s12 = new Stall("Large", "Fresh Produce");
		s12.assignVendor("The Tipsy Vineyard");
		s12.setDescription("Local wines and craft beers, poured with pride.");
		s12.setPrice(LARGE_STALL_PRICE);
		s12.setImagePath("resources/uploads/stallimage12.jpg");
		s12.setYTLink("https://www.youtube.com/embed/-I9WSDWobuw");
		
		Stall s13 = new Stall("Small", "Artisan Goods");
		s13.assignVendor("Cocoa & Crumb");
		s13.setDescription("Handmade chocolates and baked treats, sweetly fresh.");
		s13.setPrice(SMALL_STALL_PRICE);
		s13.setImagePath("resources/uploads/stallimage13.jpg");
		s13.setYTLink("https://www.youtube.com/embed/qn1M8Kyj5WM");
		
		// Set Timetable for Stalls
				setTimetable(s1, 0, 9, 0, 20, 0); // Monday
				setTimetable(s1, 1, 9, 0, 20, 0); // Tuesday
				setTimetable(s1, 2, 9, 0, 20, 0); // Wednesday
				setTimetable(s1, 3, 9, 0, 20, 0); // Thursday
				setTimetable(s1, 4, 9, 0, 20, 0); // Friday
				setTimetable(s1, 5); // Saturday
				setTimetable(s1, 6); // Sunday
				
				setTimetable(s2, 0, 8, 0, 18, 0); // Monday
				setTimetable(s2, 1, 8, 0, 18, 0); // Tuesday
				setTimetable(s2, 2, 8, 0, 18, 0); // Wednesday
				setTimetable(s2, 3, 8, 0, 18, 0); // Thursday
				setTimetable(s2, 4, 8, 0, 18, 0); // Friday
				setTimetable(s2, 5); // Saturday
				setTimetable(s2, 6); // Sunday
				
				setTimetable(s3, 0, 10, 0, 19, 0); // Monday
				setTimetable(s3, 1, 10, 0, 19, 0); // Tuesday
				setTimetable(s3, 2, 10, 0, 19, 0); // Wednesday
				setTimetable(s3, 3, 10, 0, 19, 0); // Thursday
				setTimetable(s3, 4, 10, 0, 19, 0); // Friday
				setTimetable(s3, 5, 10, 0, 16, 0); // Saturday
				setTimetable(s3, 6, 10, 0, 16, 0); // Sunday
				
				setTimetable(s4, 0, 11, 0, 17, 0); // Monday
				setTimetable(s4, 1, 11, 0, 17, 0); // Tuesday
				setTimetable(s4, 2, 11, 0, 17, 0); // Wednesday
				setTimetable(s4, 3, 11, 0, 17, 0); // Thursday
				setTimetable(s4, 4, 11, 0, 17, 0); // Friday
				setTimetable(s4, 5); // Saturday
				setTimetable(s4, 6); // Sunday
				
				setTimetable(s5, 0, 7, 0, 16, 0); // Monday
				setTimetable(s5, 1, 7, 0, 16, 0); // Tuesday
				setTimetable(s5, 2, 7, 0, 16, 0); // Wednesday
				setTimetable(s5, 3, 7, 0, 16, 0); // Thursday
				setTimetable(s5, 4, 7, 0, 16, 0); // Friday
				setTimetable(s5, 5, 7, 0, 13, 0); // Saturday
				setTimetable(s5, 6, 7, 0, 13, 0); // Sunday
				
				setTimetable(s6, 0, 9, 30, 19, 30); // Monday
				setTimetable(s6, 1, 9, 30, 19, 30); // Tuesday
				setTimetable(s6, 2, 9, 30, 19, 30); // Wednesday
				setTimetable(s6, 3, 9, 30, 19, 30); // Thursday
				setTimetable(s6, 4, 9, 30, 19, 30); // Friday
				setTimetable(s6, 5); // Saturday
				setTimetable(s6, 6, 9, 30, 16, 30); // Sunday
				
				setTimetable(s7, 0, 8, 0, 20, 0); // Monday
				setTimetable(s7, 1, 8, 0, 20, 0); // Tuesday
				setTimetable(s7, 2, 8, 0, 20, 0); // Wednesday
				setTimetable(s7, 3, 8, 0, 20, 0); // Thursday
				setTimetable(s7, 4, 8, 0, 20, 0); // Friday
				setTimetable(s7, 5); // Saturday
				setTimetable(s7, 6); // Sunday
				
				setTimetable(s8, 0, 7, 30, 18, 30); // Monday
				setTimetable(s8, 1); // Tuesday
				setTimetable(s8, 2, 7, 30, 18, 30); // Wednesday
				setTimetable(s8, 3, 7, 30, 18, 30); // Thursday
				setTimetable(s8, 4, 7, 30, 18, 30); // Friday
				setTimetable(s8, 5); // Saturday
				setTimetable(s8, 6); // Sunday
				
				setTimetable(s9, 0, 10, 0, 20, 0); // Monday
				setTimetable(s9, 1, 10, 0, 20, 0); // Tuesday
				setTimetable(s9, 2, 10, 0, 20, 0); // Wednesday
				setTimetable(s9, 3, 10, 0, 20, 0); // Thursday
				setTimetable(s9, 4, 10, 0, 20, 0); // Friday
				setTimetable(s9, 5, 10, 0, 16, 0); // Saturday
				setTimetable(s9, 6); // Sunday
				
				setTimetable(s10, 0, 6, 0, 15, 0); // Monday
				setTimetable(s10, 1, 6, 0, 15, 0); // Tuesday
				setTimetable(s10, 2, 6, 0, 15, 0); // Wednesday
				setTimetable(s10, 3, 6, 0, 15, 0); // Thursday
				setTimetable(s10, 4); // Friday
				setTimetable(s10, 5); // Saturday
				setTimetable(s10, 6); // Sunday
				
				setTimetable(s11, 0, 9, 0, 20, 0); // Monday
				setTimetable(s11, 1, 9, 0, 20, 0); // Tuesday
				setTimetable(s11, 2, 9, 0, 20, 0); // Wednesday
				setTimetable(s11, 3, 9, 0, 20, 0); // Thursday
				setTimetable(s11, 4); // Friday
				setTimetable(s11, 5, 9, 0, 16, 0); // Saturday
				setTimetable(s11, 6); // Sunday
				
				setTimetable(s12, 0, 8, 30, 19, 0); // Monday
				setTimetable(s12, 1, 8, 30, 19, 0); // Tuesday
				setTimetable(s12, 2, 8, 30, 19, 0); // Wednesday
				setTimetable(s12, 3, 8, 30, 19, 0); // Thursday
				setTimetable(s12, 4, 8, 30, 19, 0); // Friday
				setTimetable(s12, 5); // Saturday
				setTimetable(s12, 6, 8, 30, 15, 0); // Sunday
				
				setTimetable(s13, 0, 10, 0, 18, 0); // Monday
				setTimetable(s13, 1, 10, 0, 18, 0); // Tuesday
				setTimetable(s13, 2, 10, 0, 18, 0); // Wednesday
				setTimetable(s13, 3, 10, 0, 18, 0); // Thursday
				setTimetable(s13, 4, 10, 0, 18, 0); // Friday
				setTimetable(s13, 5); // Saturday
				setTimetable(s13, 6); // Sunday
		
		
		// Initialize empty stalls
		Stall emptyStall1 = new Stall("Small", "Artisan Goods");
		emptyStall1.setPrice(SMALL_STALL_PRICE);
		
		Stall emptyStall2 = new Stall("Medium", "Crafts and Demos");
		emptyStall2.setPrice(MEDIUM_STALL_PRICE);
		
		Stall emptyStall3 = new Stall("Large", "Fresh Produce");
		emptyStall3.setPrice(LARGE_STALL_PRICE);
		
		Stall emptyStall4 = new Stall("Large", "Artisan Goods");
		emptyStall4.setPrice(LARGE_STALL_PRICE);
		
		Stall emptyStall5 = new Stall("Medium", "Crafts and Demos");
		emptyStall5.setPrice(MEDIUM_STALL_PRICE);
		
		Stall emptyStall6 = new Stall("Small", "Artisan Goods");
		emptyStall6.setPrice(SMALL_STALL_PRICE);
		
		// Add Stalls to Users
		user1.addStalltoVendorList(s1);
		FinancesBean.getTransactionListStatic().add(0, new FinancesBean.Transaction(
				s1.getStallID(),
				user1.getEmailAddress(),
				"2025-06-12",
				user1.getFirstName() + " " + user1.getLastName(),
				s1.getStallSize(),
				s1.getPrice(),
				"Paypal",
				true
		));
		user2.addStalltoVendorList(s2);
		FinancesBean.getTransactionListStatic().add(0, new FinancesBean.Transaction(
				s2.getStallID(),
				user2.getEmailAddress(),
				"2025-06-25",
				user2.getFirstName() + " " + user2.getLastName(),
				s2.getStallSize(),
				s2.getPrice(),
				"Paypal",
				true
		));
		user3.addStalltoVendorList(s3);
		FinancesBean.getTransactionListStatic().add(0, new FinancesBean.Transaction(
				s3.getStallID(),
				user3.getEmailAddress(),
				"2025-07-03",
				user3.getFirstName() + " " + user3.getLastName(),
				s3.getStallSize(),
				s3.getPrice(),
				"Cash Payment",
				true
		));
		user4.addStalltoVendorList(s4);
		FinancesBean.getTransactionListStatic().add(0, new FinancesBean.Transaction(
				s4.getStallID(),
				user4.getEmailAddress(),
				"2025-07-10",
				user4.getFirstName() + " " + user4.getLastName(),
				s4.getStallSize(),
				s4.getPrice(),
				"Paypal",
				true
		));
		user5.addStalltoVendorList(s5);
		FinancesBean.getTransactionListStatic().add(0, new FinancesBean.Transaction(
				s5.getStallID(),
				user5.getEmailAddress(),
				"2025-07-15",
				user5.getFirstName() + " " + user5.getLastName(),
				s5.getStallSize(),
				s5.getPrice(),
				"Cash Payment",
				true
		));
		user6.addStalltoVendorList(s6);
		FinancesBean.getTransactionListStatic().add(0, new FinancesBean.Transaction(
				s6.getStallID(),
				user6.getEmailAddress(),
				"2025-07-20",
				user6.getFirstName() + " " + user6.getLastName(),
				s6.getStallSize(),
				s6.getPrice(),
				"Cash Payment",
				true
		));
		user7.addStalltoVendorList(s7);
		FinancesBean.getTransactionListStatic().add(0, new FinancesBean.Transaction(
				s7.getStallID(),
				user7.getEmailAddress(),
				"2025-07-25",
				user7.getFirstName() + " " + user7.getLastName(),
				s7.getStallSize(),
				s7.getPrice(),
				"Paypal",
				true
		));
		user8.addStalltoVendorList(s8);
		FinancesBean.getTransactionListStatic().add(0, new FinancesBean.Transaction(
				s8.getStallID(),
				user8.getEmailAddress(),
				"2025-08-01",
				user8.getFirstName() + " " + user8.getLastName(),
				s8.getStallSize(),
				s8.getPrice(),
				"Paypal",
				true
		));
		user9.addStalltoVendorList(s9);
		FinancesBean.getTransactionListStatic().add(0, new FinancesBean.Transaction(
				s9.getStallID(),
				user9.getEmailAddress(),
				"2025-08-05",
				user9.getFirstName() + " " + user9.getLastName(),
				s9.getStallSize(),
				s9.getPrice(),
				"Cash Payment",
				true
		));
		user10.addStalltoVendorList(s10);
		FinancesBean.getTransactionListStatic().add(0, new FinancesBean.Transaction(
				s10.getStallID(),
				user10.getEmailAddress(),
				"2025-08-10",
				user10.getFirstName() + " " + user10.getLastName(),
				s10.getStallSize(),
				s10.getPrice(),
				"Paypal",
				true
		));
		user11.addStalltoVendorList(s11);
		FinancesBean.getTransactionListStatic().add(0, new FinancesBean.Transaction(
				s11.getStallID(),
				user11.getEmailAddress(),
				"2025-08-12",
				user11.getFirstName() + " " + user11.getLastName(),
				s11.getStallSize(),
				s11.getPrice(),
				"Cash Payment",
				true
		));
		user12.addStalltoVendorList(s12);
		FinancesBean.getTransactionListStatic().add(0, new FinancesBean.Transaction(
				s12.getStallID(),
				user12.getEmailAddress(),
				"2025-08-15",
				user12.getFirstName() + " " + user12.getLastName(),
				s12.getStallSize(),
				s12.getPrice(),
				"Cash Payment",
				true
		));
		user13.addStalltoVendorList(s13);
		FinancesBean.getTransactionListStatic().add(0, new FinancesBean.Transaction(
				s13.getStallID(),
				user13.getEmailAddress(),
				"2025-08-17",
				user13.getFirstName() + " " + user13.getLastName(),
				s13.getStallSize(),
				s13.getPrice(),
				"Paypal",
				true
		));
		
		
		// Initialize Products
		ArrayList<Product> products1 = new ArrayList<>();
		ArrayList<Product> products2 = new ArrayList<>();
		ArrayList<Product> products3 = new ArrayList<>();
		ArrayList<Product> products4 = new ArrayList<>();
		ArrayList<Product> products5 = new ArrayList<>();
		ArrayList<Product> products6 = new ArrayList<>();
		ArrayList<Product> products7 = new ArrayList<>();
		ArrayList<Product> products8 = new ArrayList<>();
		ArrayList<Product> products9 = new ArrayList<>();
		ArrayList<Product> products10 = new ArrayList<>();
		ArrayList<Product> products11 = new ArrayList<>();
		ArrayList<Product> products12 = new ArrayList<>();
		ArrayList<Product> products13 = new ArrayList<>();
		
		
		// Add products to each stall
		products1.add(new Product("Apple", 1.00, "Fresh and juicy apples from local orchards."));
		products1.add(new Product("Banana", 0.50, "Sweet bananas, perfect for snacking."));
		products1.add(new Product("Carrot", 0.30, "Crunchy carrots, great for salads or snacks."));
		products2.add(new Product("Bread", 2.00, "Freshly baked bread from local bakeries."));
		products2.add(new Product("Cheese", 3.50, "Artisan cheese made from local dairy farms."));
		products3.add(new Product("Handmade Soap", 5.00, "Natural handmade soap with essential oils."));
		products3.add(new Product("Candles", 4.00, "Scented candles made from natural wax."));
		products4.add(new Product("Pottery", 15.00, "Beautiful handmade pottery for your home."));
		products4.add(new Product("Jewelry", 20.00, "Handcrafted jewelry made from local materials."));
		products5.add(new Product("Wooden Toys", 10.00, "Handcrafted wooden toys for children."));
		products5.add(new Product("Knitted Scarves", 12.00, "Warm and cozy knitted scarves for winter."));
		products6.add(new Product("Handmade Bags", 25.00, "Stylish handmade bags made from recycled materials."));
		products6.add(new Product("Leather Wallets", 30.00, "High-quality leather wallets made by local artisans."));
		products7.add(new Product("Organic Honey", 8.00, "Pure organic honey from local beekeepers."));
		products7.add(new Product("Jams", 6.00, "Homemade jams made from seasonal fruits."));
		products8.add(new Product("Herbal Tea", 4.00, "Organic herbal tea blends for relaxation."));
		products8.add(new Product("Coffee Beans", 10.00, "Freshly roasted coffee beans from local roasters."));
		products9.add(new Product("Handmade Candles", 7.00, "Natural candles made with essential oils."));
		products9.add(new Product("Essential Oils", 15.00, "Pure essential oils for aromatherapy."));
		products10.add(new Product("Ceramic Mugs", 12.00, "Handcrafted ceramic mugs for your morning coffee."));
		products10.add(new Product("Glass Vases", 18.00, "Beautiful glass vases for your flowers."));
		products11.add(new Product("Organic Vegetables", 2.00, "Fresh organic vegetables from local farms."));
		products11.add(new Product("Free Range Eggs", 3.00, "Fresh eggs from free-range chickens."));
		products12.add(new Product("Local Wine", 15.00, "Fine wine produced by local vineyards."));
		products12.add(new Product("Craft Beer", 10.00, "Locally brewed craft beer with unique flavors."));
		products13.add(new Product("Handmade Chocolates", 5.00, "Delicious handmade chocolates with various fillings."));
		products13.add(new Product("Baked Goods", 4.00, "Freshly baked goods including cookies and pastries."));
		
		
		// Assign products to stalls
		s1.setProduct(products1);
		s2.setProduct(products2);
		s3.setProduct(products3);
		s4.setProduct(products4);
		s5.setProduct(products5);
		s6.setProduct(products6);
		s7.setProduct(products7);
		s8.setProduct(products8);
		s9.setProduct(products9);
		s10.setProduct(products10);
		s11.setProduct(products11);
		s12.setProduct(products12);
		s13.setProduct(products13);
		
		
		// Add stalls to zones
		z1.addStall(s1);
		z1.addStall(s2);
		z2.addStall(s3);
		z2.addStall(s4);
		z3.addStall(s5);
		z3.addStall(s6);
		z2.addStall(s7);
		z2.addStall(s8);
		z3.addStall(s9);
		z3.addStall(s10);
		z1.addStall(s11);
		z1.addStall(s12);
		z2.addStall(s13);

		
		// Add empty stalls to zones
		z1.addStall(emptyStall3);
		z2.addStall(emptyStall1);
		z2.addStall(emptyStall4);
		z2.addStall(emptyStall6);
		z3.addStall(emptyStall2);
		z3.addStall(emptyStall5);
		
		
		// Add zones to zoneBean
		zoneBean.getZoneList().add(z1);
		zoneBean.getZoneList().add(z2);
		zoneBean.getZoneList().add(z3);
		
		// Initialize advertisements videos
		ArrayList<Video> videos = new ArrayList<>();
		videos.add(new Video("Come Join Us!", "https://www.youtube.com/embed/qn1M8Kyj5WM", "All welcome!! Please join us weekly at Green Valley Farmers Market. Come meet our Vendors!"));
		videos.add(new Video("Shop Local.", "https://www.youtube.com/embed/-I9WSDWobuw", "Buying fresh, local food direct from the farmer."));
		advertisements.setVideoList(videos);
		
		// Initialize advertisements images
		ArrayList<Image> imageList = new ArrayList<>();
		imageList.add(0, new Image("Halloween Market!", "Join us for a spook-tacular Halloween Farmers Market-fresh produce, festive treats, and frightful fun for all ages. Sunday, October 19th, 10am - 5pm.", "HalloweenAdvert.jpeg"));
		imageList.add(1, new Image("Fall Family Funday!", "Don't miss our Fall Family Fun Day at the farmers market-featuring a festive pumpkin carving event, seasonal treats, and fun for all ages! Saturday, October 11th, 9:30am - 2pm.", "FallFestival.jpeg"));
		imageList.add(2, new Image("New Sunflowers in stock!", "Come brighten your day, in the Fresh Produce zone. Limited supply.", "sunflower.jpeg"));
		advertisements.setImageList(imageList);
	
		System.out.println("Initialization complete.");
	}
}