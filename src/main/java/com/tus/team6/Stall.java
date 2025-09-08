package com.tus.team6;

import java.io.Serializable;
import java.util.ArrayList;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;

import org.primefaces.model.file.UploadedFile;

@ManagedBean
@ViewScoped
public class Stall implements Serializable {
	private static final long serialVersionUID = 1L;
	
	String vendorName;
	String stallSize;
	String zone;
	private double price;
	private boolean available;
	private boolean canEdit;
	private static int count;
	private int stallID;
	
	ArrayList<Product> product = new ArrayList<Product>();
	
	private String imagePath="resources/images/stalls/default-stall.jpg";
	private transient UploadedFile uploadedFile;
	private String description ="Stall details and description can go here.";
	private String YTLink = "";
	
	private Timetable timetable = new Timetable();

	@ManagedProperty(value = "#{zoneBean}")
	private ZoneBean zoneBean;

	public Stall(String stallSize, String zone) {// Admin creates this and sets the stall size and zone
		super();
		this.stallSize = stallSize;
		this.zone = zone;
		this.vendorName = "None";
		this.available = true;
		count++;
		this.stallID = count;
		if(stallSize.equals("Large")){
			this.price = 120;
		}else if(stallSize.equals("Medium")){
			this.price = 100;
		}else {
			this.price = 80;
		}				
	}

	public Stall() {
		super();
		count++;
		this.stallID = count;
	}
	public int getStallID() {
		return stallID;
	}

	public void setStallID(int stallID) {
		this.stallID = stallID;
	}

	public boolean getCanEdit() {
		return canEdit;
	}

	public void setCanEdit(boolean canEdit) {
		this.canEdit = canEdit;
	}

	public ZoneBean getZoneBean() {
		return zoneBean;
	}

	public void setZoneBean(ZoneBean zoneBean) {
		this.zoneBean = zoneBean;
	}

	public String getVendorName() {
		return vendorName;
	}

	public String getStallSize() {
		return stallSize;
	}

	public String getZone() {
		return zone;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setStallSize(String stallSize) {
		this.stallSize = stallSize;
	}

	public void setZone(String zone) {
		this.zone = zone;
	}
	
	
	public void setAvailable(boolean available) {
		this.available = available;
	}

	public ArrayList<Product> getProduct() {
		return product;
	}

	public void setProduct(ArrayList<Product> product) {
		this.product = product;
	}

	public void assignVendor(String name) {
		this.vendorName = name;
		this.available = false;
	}

	public String createStall() {

		for (Zone z : zoneBean.getZoneList()) {
			if (z.getName().equals(zone)) {
				this.available = true;
				z.addStall(this);
				System.out.println("Stall " + stallSize + " added to: " + z.getName() + ", total number of stalls: " + z.getNumStalls());
				break;
			}
		}

		return "stallCreation?faces-redirect=true";
	}

	public Stall returnIfAvailable() {
		if (this.available) {
			return this;
		}
		return null;
	}

	public UploadedFile getUploadedFile() {
		return uploadedFile;
	}

	public void setUploadedFile(UploadedFile uploadedFile) {
		this.uploadedFile = uploadedFile;
	}

	public String getImagePath() {
		return imagePath;
	}


	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}
	public String getYTLink() {
		return YTLink;
	}

	public void setYTLink(String yTLink) {
		YTLink = yTLink;
	}
	
	public Timetable getTimetable() {
		return timetable;
	}

	public void setTimetable(Timetable timetable) {
		this.timetable = timetable;
	}

	@Override
	public String toString() {
		return "Stall [vendorName=" + vendorName + ", stallSize=" + stallSize + ", zone=" + zone + ", price=" + price
				+ ", available=" + available + ", canEdit=" + canEdit + ", stallID=" + stallID + "]";
	}
	
//	@Override
//	public String toString() {
//		return "Stall [vendorName=" + vendorName + ", stallSize=" + stallSize + ", zone=" + zone + ", available=" + available + "]";
//	}

		

}

