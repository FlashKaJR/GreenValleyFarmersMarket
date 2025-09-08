package com.tus.team6;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductBeanTest {

    private ProductBean productBean;

    @BeforeEach
    public void setUp() {
        productBean = new ProductBean();
    }

    //When vendor name match, the product should be successfully added to the stall
    @Test
    public void testVendorName_AddProduct() {
        ZoneBean zoneBean = new ZoneBean();
        Zone zone = new Zone();
        Stall stall = new Stall("Large", "Zone1");
        stall.setVendorName("VendorA");
        stall.setStallID(1);
        zone.getStallList().add(stall);
        zoneBean.getZoneList().add(zone);

        productBean.setZoneBean(zoneBean);
        productBean.getNewProduct().setProductName("Apple");
        productBean.getNewProduct().setVendorName("VendorA");
        productBean.getNewProduct().setStallId(1);

        String result = productBean.createProduct();

        assertEquals("success", result);
        assertEquals(1, stall.getProduct().size());
        assertEquals("Apple", stall.getProduct().get(0).getProductName());
    }



    // If a product with the same name already exists, it should be updated
    @Test
    public void testProductFoundAndUpdated() {
        Product existing = new Product();
        existing.setProductName("Apple");
        existing.setVendorName("VendorA");

        ZoneBean zoneBean = new ZoneBean();
        Zone zone = new Zone();
        Stall stall = new Stall("Medium", "Zone3");
        stall.setVendorName("VendorA");
        stall.setStallID(3);
        stall.getProduct().add(existing);
        zone.getStallList().add(stall);
        zoneBean.getZoneList().add(zone);

        productBean.setZoneBean(zoneBean);
        productBean.getNewProduct().setProductName("Apple");
        productBean.getNewProduct().setVendorName("VendorA");
        productBean.getNewProduct().setStallId(3);

        String result = productBean.updateProduct();

        assertEquals("product updated successfully", result);
        assertEquals(1, stall.getProduct().size());
        assertEquals("Apple", stall.getProduct().get(0).getProductName());
    }

    // If no matching product is found, update should fail giving error message "product not found"
    @Test
    public void testProductNotFound() {
        Product existing = new Product();
        existing.setProductName("Mango");
        existing.setVendorName("VendorY");

        ZoneBean zoneBean = new ZoneBean();
        Zone zone = new Zone();
        Stall stall = new Stall("Small", "Zone4");
        stall.setVendorName("VendorY");
        stall.setStallID(4);
        stall.getProduct().add(existing);
        zone.getStallList().add(stall);
        zoneBean.getZoneList().add(zone);

        productBean.setZoneBean(zoneBean);
        productBean.getNewProduct().setProductName("Orange");
        productBean.getNewProduct().setVendorName("VendorX");
        productBean.getNewProduct().setStallId(99);

        String result = productBean.updateProduct();

        assertEquals("product not found", result);
    }

    // If ZoneBean is null, updateProduct should return message
    @Test
    public void testUpdateProduct_withNullZoneBean_shouldReturnNotFound() {
        productBean.setZoneBean(null);
        String result = productBean.updateProduct();
        assertEquals("update failed", result);
    }

    // Deleting an existing product 
    @Test
    public void testDeleteProduct_success() {
        Product p = new Product();
        p.setProductName("Apple");

        Stall stall = new Stall("Large", "Z1");
        stall.setStallID(5);
        stall.getProduct().add(p);

        Zone zone = new Zone();
        zone.getStallList().add(stall);

        ZoneBean zoneBean = new ZoneBean();
        zoneBean.getZoneList().add(zone);

        productBean.setZoneBean(zoneBean);
        productBean.deleteProduct(p);

        assertEquals("Product deleted successfully", productBean.getDeleteStatusMessage());
        assertTrue(stall.getProduct().isEmpty());
    }

    // delete product that does'nt exists gives an error "Product not found"
    @Test
    public void testDeleteProduct_notFound() {
        Product p = new Product();
        p.setProductName("Apple");

        Stall stall = new Stall("Large", "Z1");
        stall.setStallID(6);

        Zone zone = new Zone();
        zone.getStallList().add(stall);

        ZoneBean zoneBean = new ZoneBean();
        zoneBean.getZoneList().add(zone);

        productBean.setZoneBean(zoneBean);
        productBean.deleteProduct(p);

        assertEquals("Product not found", productBean.getDeleteStatusMessage());
    }

    // init() checks newProduct is not null
    @Test
    public void testInit_setsNewProduct() {
        productBean.init();
        assertNotNull(productBean.getNewProduct());
    }

    // toString() should return a string that contains "ProductBean"
    @Test
    public void testToString_notNull() {
        String str = productBean.toString();
        assertTrue(str.contains("ProductBean"));
    }
    
    @Test
    public void testProductGettersAndSetters() {
    	Product product = new Product("TestProduct", 10.0, "TestDescription");
    	product.setVendorName("TestVendor");
    	product.setPrice(10.0);
		product.setProductDescription("TestDescription");

		assertEquals("TestVendor", product.getVendorName());
		assertEquals(10.0, product.getPrice(), 0.01);
		assertEquals("TestDescription", product.getProductDescription());
    }
}
