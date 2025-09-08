package com.tus.team6;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FileUploadViewTest {

    private FileUploadView fileUploadView;
    private Advertisements advertisements;

    @BeforeEach
    public void setUp() {
        fileUploadView = new FileUploadView();
        advertisements = new Advertisements();
        fileUploadView.setAdvertisements(advertisements);
    }

    @Test
    public void testInitialFileIsNull() {
        assertNull(fileUploadView.getFile(), "File should be null initially");
    }

    @Test
    public void testSetAndGetFileName() {
        fileUploadView.setFileName("example.png");
        assertEquals("example.png", fileUploadView.getFileName(), "File name should be correctly set and returned");
    }

    @Test
    public void testSetAdvertisements() {
        assertDoesNotThrow(() -> fileUploadView.setAdvertisements(advertisements), "Setting advertisements should not throw exceptions");
    }

    @Test
    public void testAddImageSuccessfully() {
        advertisements.setNewTitle("Test Image");
        advertisements.setNewDescription("A test image for unit test");
        advertisements.setUploadedFileName("test.jpg");

        int initialSize = advertisements.getImageList().size();

        advertisements.addImage("test.jpg");

        assertEquals(initialSize + 1, advertisements.getImageList().size(), "Image list should grow by 1 after adding image");

      Image addedImage = advertisements.getImageList().get(advertisements.getImageList().size() - 1);

        assertEquals("Test Image", addedImage.getImageTitle(), "Image title should match");
        assertEquals("A test image for unit test", addedImage.getImageDescription(), "Image description should match");
        assertEquals("test.jpg", addedImage.getFileName(), "Image filename should match");
    }

    @Test
    public void testEnableVideoFormAndImageFormFlags() {
        advertisements.enableVideoForm();
        assertTrue(advertisements.isShowVideoForm(), "Video form should be visible");
        assertFalse(advertisements.isShowImageForm(), "Image form should be hidden when video form is enabled");

        advertisements.enableImageForm();
        assertTrue(advertisements.isShowImageForm(), "Image form should be visible");
        assertFalse(advertisements.isShowVideoForm(), "Video form should be hidden when image form is enabled");
    }
}
