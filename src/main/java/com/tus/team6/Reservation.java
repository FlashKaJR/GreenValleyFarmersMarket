package com.tus.team6;

import java.io.Serializable;
import java.util.ArrayList;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;

import com.tus.team6.util.FacesContextWrapper;


@ManagedBean(name = "reservation")
@SessionScoped
public class Reservation implements Serializable {
	private static final long serialVersionUID = 1L;

	// ===== Cart item (static + Serializable) =====
	public static class CartItem implements Serializable {
		private static final long serialVersionUID = 1L;
		private String zone;
		private String size;
		private double price;

        public CartItem() {}
        public CartItem(String zone, String size, double price) {
            this.zone = zone; 
            this.size = size; 
            this.price = price;
        }
        public String getZone() { 
        	return zone; 
        }
        public void setZone(String zone) { 
        	this.zone = zone; 
        }
        public String getSize() { 
        	return size; 
        }
        public void setSize(String size) { 
        	this.size = size; 
        }
        public double getPrice() { 
        	return price; 
        }
        public void setPrice(double price) { 
        	this.price = price; 
        }
    }

	// ===== Original fields =====
	private static ArrayList<Stall> availableStalls = new ArrayList<>();
	private static ArrayList<Stall> adminReviewList = new ArrayList<>();

	// Selection fields for UI
	private String selectedZone;
	private String selectedStallSize;

	// DI ZoneBean (kept as in your working version)
	@ManagedProperty(value = "#{zoneBean}")
	private ZoneBean zoneBean = new ZoneBean();

	// DI Login (kept as in your working version)
	@ManagedProperty(value = "#{login}")
	private Login login = new Login();

	// Single-reservation fields (compat)
	private Stall stall;
	private String stallSize;
	private String zoneName;
	private double price;
	private Stall selectedStall;
	private boolean cashPaymentConfirmed = false;

	private FacesContextWrapper contextWrapper;

	// ===== Cart state (simple, no capacity logic here) =====
	private ArrayList<CartItem> cartItems = new ArrayList<>();

    // ===== Lifecycle =====
    @PostConstruct
    public void init() { 
    	refreshAvailableStalls(); 
    }

	// ===== Messaging helper =====
	private void addMsg(FacesMessage.Severity sev, String text) {
		if (contextWrapper != null) {
			contextWrapper.addMessage(null, new FacesMessage(sev, text, null));
			return;
		}
		FacesContext fc = FacesContext.getCurrentInstance();
		if (fc != null) fc.addMessage(null, new FacesMessage(sev, text, null));
	}

	// ===== Getters/Setters (unchanged where possible) =====
	public void setContextWrapper(FacesContextWrapper contextWrapper) { this.contextWrapper = contextWrapper; }

	public FacesContextWrapper getContextWrapper() { 
		return contextWrapper; 
	}

    public String getSelectedZone() { 
    	return selectedZone; 
    }
    public void setSelectedZone(String selectedZone) {
        this.selectedZone = selectedZone;
        this.selectedStallSize = null; // optional: reset size on zone change
    }


    public String getSelectedStallSize() { 
    	return selectedStallSize; 
    }
    public void setSelectedStallSize(String selectedStallSize) { 
    	this.selectedStallSize = selectedStallSize; 
    }

    public Stall getStall() { 
    	return stall; 
    }
    public void setStall(Stall stall) { 
    	this.stall = stall; 
    }

    public Stall getSelectedStall() { 
    	return selectedStall; 
    }
    public void setSelectedStall(Stall selectedStall) { 
    	this.selectedStall = selectedStall; 
    }

    public String getStallSize() { 
    	return stallSize; 
    }
    public void setStallSize(String stallSize) { 
    	this.stallSize = stallSize; 
    }

    public String getZoneName() { 
    	return zoneName; 
    }
    public void setZone(String zoneName) { 
    	this.zoneName = zoneName; 
    }

    public double getPrice() { 
    	return price; 
    }
    public void setPrice(double price) { 
    	this.price = price; 
    }

    public ZoneBean getZoneBean() { 
    	return zoneBean; 
    }
    public void setZoneBean(ZoneBean zoneBean) { 
    	this.zoneBean = zoneBean; }

    public boolean isCashPaymentConfirmed() { 
    	return cashPaymentConfirmed; 
    }
    public void setCashPaymentConfirmed(boolean v) { 
    	this.cashPaymentConfirmed = v; 
    }

    public ArrayList<Stall> getAvailableStalls() { 
    	return availableStalls; 
    }
    public void setAvailableStalls(ArrayList<Stall> availableStalls) { 
    	Reservation.availableStalls = availableStalls; 
    }

    public ArrayList<Stall> getAdminReviewList() { 
    	return adminReviewList; 
    }

    public Login getLogin() { 
    	return login; 
    }
    public void setLogin(Login login) { 
    	this.login = login; 
    }

    // ===== Zones / Sizes (original access pattern) =====
    public ArrayList<String> getAvailableZones(){
        ArrayList<String> result = new ArrayList<>();
        for (Zone z: zoneBean.getZoneList()) {
            String zone = z.getName();
            if (zone != null && !result.contains(zone)) {
                result.add(zone);
            }
        }
        return result;
    }
    
    public void refreshAvailableStalls() {
		availableStalls.clear();
		if (zoneBean == null) return;
		for (Zone z : zoneBean.getZoneList()) {
			for (Stall s : z.getStallList()) {
				if (s.isAvailable()) {
					s.setZone(z.getName());
					availableStalls.add(s);
				}
			}
		}
	}

	public ArrayList<String> getAvailableStallSizes(){
		ArrayList<String> result = new ArrayList<>();
		if (selectedZone == null || selectedZone.isEmpty()) return result;
		for (Zone z : zoneBean.getZoneList()) {
			for (Stall s : availableStalls) {
				if (z.getName().equals(s.getZone()) && z.getName().equals(selectedZone)) {
					String size = s.getStallSize();
					if (size != null && !result.contains(size)) {
						result.add(size);
					}
				}
			}
		}
		return result;
	}

	// ===== Legacy single-selection =====
	public Stall selectedStall() {
		for (Zone z : zoneBean.getZoneList()) {
			if (z.getName() != null && z.getName().equals(selectedZone)) {
				for (Stall s : z.getStallList()) {
					if (s.isAvailable() && s.getStallSize() != null && s.getStallSize().equals(selectedStallSize)) {
						s.setAvailable(false);
						return s;
					}
				}
			}
		}
		return null;
	}

	public String goToDetailsPage() {
		if (!cartItems.isEmpty()) {
			return "reservationDetails.xhtml?faces-redirect=true";
		}
		Stall found = null;
		for (Stall s : availableStalls) {
			if (selectedZone != null && selectedZone.equals(s.getZone())
					&& selectedStallSize != null && selectedStallSize.equals(s.getStallSize())) {
				found = s; break;
			}
		}
		this.selectedStall = found;
		return "reservationDetails.xhtml?faces-redirect=true";
	}

	public String resetReservation() {
		this.selectedZone = null;
		this.selectedStallSize = null;
		this.selectedStall = null;
		this.cashPaymentConfirmed = false;
		clearCart();
		refreshAvailableStalls();
		return "stallReserve.xhtml?faces-redirect=true";
	}

	// ===== Cart (baseline: add/remove/clear/total; no capacity logic) =====
	public ArrayList<CartItem> getCartItems() { return cartItems; }
	public boolean isCartEmpty() { return cartItems == null || cartItems.isEmpty(); }

	public void addCurrentSelectionToCart() {
		if (selectedZone == null || selectedZone.isEmpty()) {
			addMsg(FacesMessage.SEVERITY_WARN, "Please select a zone.");
			return;
		}
		if (selectedStallSize == null || selectedStallSize.isEmpty()) {
			addMsg(FacesMessage.SEVERITY_WARN, "Please select a stall size.");
			return;
		}

		int remaining = availableCount(selectedZone, selectedStallSize) - cartCount(selectedZone, selectedStallSize);
		if (remaining <= 0) {
			addMsg(FacesMessage.SEVERITY_ERROR, "No more stalls of this size in " + selectedZone + ".");
			// clear selection so the button disables immediately
			selectedStallSize = null;
			return;
		}

		double priceForSelection = lookupPrice(selectedZone, selectedStallSize);
		if (priceForSelection <= 0.0) {
			addMsg(FacesMessage.SEVERITY_ERROR, "Price not available for the selected stall.");
			return;
		}

		cartItems.add(new CartItem(selectedZone, selectedStallSize, priceForSelection));
		cashPaymentConfirmed = false;

		// If that was the last one, clear the size so UI disables Add right away
		if (availableCount(selectedZone, selectedStallSize) - cartCount(selectedZone, selectedStallSize) <= 0) {
			selectedStallSize = null;
		}

		addMsg(FacesMessage.SEVERITY_INFO, "Added to cart.");
	}

	// Show label like: "Small (2 left) - 35.00"
	public String labelFor(String size) {
		if (size == null || selectedZone == null || selectedZone.isEmpty()) return "";
		int remaining = availableCount(selectedZone, size) - cartCount(selectedZone, size);
		double price = lookupPrice(selectedZone, size);
		return size + " (" + remaining + " left) - €" + String.format("%.2f", price);
	}

	public ArrayList<String> getAvailableStallSizesFiltered() {
		refreshAvailableStalls();
		ArrayList<String> base = getAvailableStallSizes();
		ArrayList<String> out = new ArrayList<String>();
		for (int i = 0; i < base.size(); i++) {
			String size = base.get(i);
			int remaining = availableCount(selectedZone, size) - cartCount(selectedZone, size);
			if (remaining > 0) out.add(size);
		}
		return out;
	}


	public void removeItemAt(int index) {
		if (index >= 0 && index < cartItems.size()) {
			cartItems.remove(index);
			addMsg(FacesMessage.SEVERITY_INFO, "Item removed.");
		}
	}

	public void clearCart() {
		cartItems.clear();
		cashPaymentConfirmed = false;
		addMsg(FacesMessage.SEVERITY_INFO, "Cart cleared.");
	}

	public String getCartTotal() {
		double total = 0.0;
		for (int i = 0; i < cartItems.size(); i++) {
			total += cartItems.get(i).getPrice();
		}
		String cartTotal = String.format("%.2f", total);
		return "€"+cartTotal;
	}

	// Accurate price lookup from zone's stall list
	private double lookupPrice(String zone, String size) {
		if (zoneBean == null || zone == null || size == null) return 0.0;
		for (Zone z : zoneBean.getZoneList()) {
			if (z.getName() != null && z.getName().equals(zone)) {
				for (Stall s : z.getStallList()) {
					if (s.getStallSize() != null && s.getStallSize().equals(size)) {
						return s.getPrice();
					}
				}
			}
		}
		return 0.0;
	}

	private int availableCount(String zone, String size) {
		if (zoneBean == null || zone == null || size == null) return 0;
		int count = 0;
		for (Zone z : zoneBean.getZoneList()) {
			if (z.getName() != null && z.getName().equals(zone)) {
				for (Stall s : z.getStallList()) {
					if (s.getStallSize() != null && s.getStallSize().equals(size) && s.isAvailable()) {
						count++;
					}
				}
			}
		}
		return count;
	}

	// How many of (zone,size) are already in the cart
	private int cartCount(String zone, String size) {
		if (zone == null || size == null) return 0;
		int cnt = 0;
		for (int i = 0; i < cartItems.size(); i++) {
			CartItem ci = cartItems.get(i);
			if (zone.equals(ci.getZone()) && size.equals(ci.getSize())) cnt++;
		}
		return cnt;
	}

	// Expose remaining for the currently selected pair (used by the Add button)
	public int getRemainingForSelected() {
		if (selectedZone == null || selectedZone.isEmpty()
				|| selectedStallSize == null || selectedStallSize.isEmpty()) return 0;
		return availableCount(selectedZone, selectedStallSize) - cartCount(selectedZone, selectedStallSize);
	}

	// Allocate on checkout (baseline; no pre-validation here)
	private Stall allocateStallFor(String zone, String size) {
		if (zoneBean == null || zone == null || size == null) return null;
		for (Zone z : zoneBean.getZoneList()) {
			if (z.getName() != null && z.getName().equals(zone)) {
				for (Stall s : z.getStallList()) {
					if (s.getStallSize() != null && s.getStallSize().equals(size) && s.isAvailable()) {
						s.setAvailable(false);
						// reflect in availableStalls list if present
						for (int i = 0; i < availableStalls.size(); i++) {
							if (availableStalls.get(i) == s) {
								availableStalls.remove(i);
								break;
							}
						}
						return s;
					}
				}
			}
		}
		return null;
	}

    public void confirmCashPaymentForCart() {
        if (cartItems.isEmpty()) {
            addMsg(FacesMessage.SEVERITY_WARN, "Your cart is empty.");
            return;
        }

        // allocate each line
        for (int i = 0; i < cartItems.size(); i++) {
            CartItem ci = cartItems.get(i);
            Stall allocated = allocateStallFor(ci.getZone(), ci.getSize());
            if (allocated == null) {
                addMsg(FacesMessage.SEVERITY_ERROR,
                    "Reservation failed for " + ci.getZone() + " / " + ci.getSize() + ".");
                cashPaymentConfirmed = false;
                return;
            }
            
            adminReviewList.add(allocated);
            availableStalls.remove(allocated);
            
            FinancesBean.getTransactionListStatic().add(0, new FinancesBean.Transaction( 
            		allocated.getStallID(),
            		login.getCurrentUser().getEmailAddress(),
            		java.time.LocalDate.now().toString(), 
            		login.getCurrentUser().getFirstName() + " " + 
            		login.getCurrentUser().getLastName(), 
            		allocated.getStallSize(), 
            		allocated.getPrice(), 
            		"Cash Payment",
            		false));
            login.getCurrentUser().setCashOwed(login.getCurrentUser().getCashOwed() + allocated.getPrice());
            
            
        }

        cashPaymentConfirmed = true;
        cartItems.clear();

        FacesContext fc = FacesContext.getCurrentInstance();
        if (fc != null && fc.getExternalContext() != null && fc.getExternalContext().getFlash() != null) {
            fc.getExternalContext().getFlash().setKeepMessages(true);
        }
        addMsg(FacesMessage.SEVERITY_INFO,
            "Please pay at the market office. An admin will confirm your reservation(s).");
    }
    
    public void finalizeCashPayment(int Id, String email) { // If cash payment is confirmed, finalize the reservation
    	//find user by email
    	User user = null;
    	for (User u : UserBean.getUsersStatic()) {
    		if (u.getEmailAddress().equals(email)) {
    			user = u;
				break;
    		}
    	}
    	
    	if (user == null) {
			addMsg(FacesMessage.SEVERITY_ERROR, "User not found for email: " + email);
			return;
		}
    	
		//find stall by Id
		Stall allocated = null;
		for (Stall s : adminReviewList) {
			if (s.getStallID() == Id) {
				allocated = s;
				break;
			}
		}
		
		if (allocated == null) {
			addMsg(FacesMessage.SEVERITY_ERROR, "Stall not found for ID:" + Id);
			return;
		}
		
		//find transaction by stall ID and email and set accepted to true
		for (FinancesBean.Transaction t : FinancesBean.getTransactionListStatic()) {
			if (t.getStallId() == Id && t.getEmail().equals(email)) {
				t.setAccepted(true);
				break;
			}
		}
		user.addStalltoVendorList(allocated);
		user.setCashOwed(user.getCashOwed() - allocated.getPrice());
		adminReviewList.remove(allocated);
    }
    
    public void declineCashPayment(int Id, String email) { // If cash payment is declined, remove the stall from admin review list
    	//find user by email
    	User user = null;
    	for (User u : UserBean.getUsersStatic()) {
    		if (u.getEmailAddress().equals(email)) {
    			user = u;
				break;
    		}
    	}
    	
    	if (user == null) {
			addMsg(FacesMessage.SEVERITY_ERROR, "User not found for email: " + email);
			return;
		}
    	
		//find stall by Id
		Stall allocated = null;
		for (Stall s : adminReviewList) {
			if (s.getStallID() == Id) {
				allocated = s;
				break;
			}
		}
		
		if (allocated == null) {
			addMsg(FacesMessage.SEVERITY_ERROR, "Stall not found for ID:" + Id);
			return;
		}
		
		//remove stall from admin review list
		adminReviewList.remove(allocated);
		availableStalls.add(allocated);
		allocated.setAvailable(true);
		user.setCashOwed(user.getCashOwed() - allocated.getPrice());
		
		for (FinancesBean.Transaction t : FinancesBean.getTransactionListStatic()) {
			if (t.getStallId() == Id) {
				t.setAmount(0.0);
				t.setDeclined(true);
				break;
			}
		}
		
    }
		

	public void confirmPaypalPayment() {// calculate total and redirect to Paypal for payment authorization
		try {
			double total = 0.0;
			for (CartItem item : cartItems) {
				total += item.getPrice();
			}
			PaymentServices paymentServices = new PaymentServices();
			String approvalLink = paymentServices.authorizePayment(total);
			FacesContext.getCurrentInstance().getExternalContext().redirect(approvalLink);
		} catch (Exception ex) {
			addMsg(FacesMessage.SEVERITY_ERROR, "PayPal error: " + ex.getMessage());
		}
	}
	
	public void finalizePaypalPayment() { // If paypal payment is successful, finalize the reservation
		for (int i = 0; i < cartItems.size(); i++) {
			CartItem ci = cartItems.get(i);
			Stall allocated = allocateStallFor(ci.getZone(), ci.getSize());
			if (allocated == null) {
				addMsg(FacesMessage.SEVERITY_ERROR,
						"Allocation failed for " + ci.getZone() + " / " + ci.getSize() + ".");
				return;
			}
			availableStalls.remove(allocated);
			login.getCurrentUser().addStalltoVendorList(allocated);
			
			FinancesBean.getTransactionListStatic().add(0, new FinancesBean.Transaction( 
					allocated.getStallID(),
					login.getCurrentUser().getEmailAddress(),
					java.time.LocalDate.now().toString(), 
					login.getCurrentUser().getFirstName() + " " + 
					login.getCurrentUser().getLastName(), 
					allocated.getStallSize(), 
					allocated.getPrice(), 
					"PayPal",
					true));
		}
		cartItems.clear();
		addMsg(FacesMessage.SEVERITY_INFO,
				"Your reservation(s) are confirmed. Thank you for your payment.");
	}

	public void handlePaypalReturn() { // Handle Paypal return after payment authorization
		FacesContext context = FacesContext.getCurrentInstance();
		String paymentId = context.getExternalContext().getRequestParameterMap().get("paymentId");
		String payerId = context.getExternalContext().getRequestParameterMap().get("PayerID");
		if (paymentId != null && payerId != null) finalizePaypalPayment();
	}

	public String backToSelection() {
		return "stallReserve.xhtml?faces-redirect=true";
	}
}