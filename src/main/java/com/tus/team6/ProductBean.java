package com.tus.team6;

import java.io.Serializable;
import java.util.ArrayList;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;

@ManagedBean(name = "product")
@ViewScoped
public class ProductBean implements Serializable {//to survive page refresh
	private static final long serialVersionUID = 1L;

	@ManagedProperty(value= "#{zoneBean}")
	private ZoneBean zoneBean;

	@Override
	public String toString() {
		return "ProductBean [zoneBean=" + zoneBean + ", newProduct=" + newProduct + ", statusMessage=" + statusMessage
				+ ", deleteStatusMessage=" + deleteStatusMessage + "]";
	}



	private Product newProduct = new Product();
	private String statusMessage; 
	private String deleteStatusMessage;

	public String getDeleteStatusMessage() {
		return deleteStatusMessage;
	}

	public void setDeleteStatusMessage(String deleteStatusMessage) {
		this.deleteStatusMessage = deleteStatusMessage;
	}

	public ZoneBean getZoneBean() {
		return zoneBean;
	}

	public void setZoneBean(ZoneBean zoneBean) {
		this.zoneBean = zoneBean;
	}

	public Product getNewProduct() {
		return newProduct; 
	}

	public void setNewProduct(Product newProduct) {
		this.newProduct = newProduct;
	}

	public String getStatusMessage() {
		return statusMessage;
	}

	public void setStatusMessage(String statusMessage) {
		this.statusMessage = statusMessage;
	}

	public String createProduct() {
		try {
			ArrayList<Zone> zoneList= new ArrayList<Zone>();
			if(zoneBean != null) { //if zone is null 
				zoneList= zoneBean.getZoneList();
				for(Zone zone:zoneList) {	
					ArrayList<Stall> stallList= zone.getStallList();
					for (Stall stall : stallList) {
						if(stall.getStallID()==newProduct.getStallId()) {
							stall.getProduct().add(newProduct);
							System.out.println(newProduct);
						}	
					}
				}
			}
			newProduct = new Product();
			statusMessage = "success";
			return statusMessage;
		} catch (Exception e) {
			statusMessage = "failure";
			System.out.println(e);
			return statusMessage;
		}
	}

	public String updateProduct() {
		try {
			boolean productUpdated = false;
			System.out.println(zoneBean.toString());

			if (zoneBean != null) {
				ArrayList<Zone> zoneList = zoneBean.getZoneList();

				for (Zone zone : zoneList) {
					for (Stall stall : zone.getStallList()) {
						if (stall.getStallID()==newProduct.getStallId()) {
							ArrayList<Product> productList = stall.getProduct();

							for (int i = 0; i < productList.size(); i++) {
								Product existingProduct = productList.get(i);

								// Assuming product name is the unique identifier
								if (existingProduct.getProductName() != null &&
										existingProduct.getProductName().equalsIgnoreCase(newProduct.getProductName())) {

									productList.set(i, newProduct); // Replace with updated product
									productUpdated = true;
									break;
								}
							}
						}
					}
				}
			}

			if (productUpdated) {
				statusMessage = "product updated successfully";
			} else {
				statusMessage = "product not found";
			}

			newProduct = new Product(); // reset after update
			return statusMessage;

		} catch (Exception e) {
			e.printStackTrace();
			statusMessage = "update failed";
			return statusMessage;
		}
	}


	public void deleteProduct(Product productToDelete) {
	    boolean productDeleted = false;

	    if (zoneBean != null) {
	        for (Zone zone : zoneBean.getZoneList()) {
	            for (Stall stall : zone.getStallList()) {
	                ArrayList<Product> productList = stall.getProduct();
	                if (productList.remove(productToDelete)) {
	                    productDeleted = true;
	                    break;
	                }
	            }
	            if (productDeleted) break;
	        }
	    }

	    deleteStatusMessage = productDeleted ? "Product deleted successfully" : "Product not found";
	}



	@PostConstruct
	public void init() {
		if (newProduct == null) {
			newProduct = new Product();
			statusMessage = null;
		}
	}

}
