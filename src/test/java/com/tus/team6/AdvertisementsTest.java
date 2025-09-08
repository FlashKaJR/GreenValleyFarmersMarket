package com.tus.team6;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class AdvertisementsTest {

	private Advertisements ads;
	private Image image;
	private Video video;

	@BeforeEach
	public void setUp() {
		ads = new Advertisements();
		image = new Image();
		video = new Video();
	}

	@Test
	public void testAddValidVideo() {
		int initialSize = ads.getVideoList().size();

		ads.setNewTitle("Test Title");
		ads.setNewEmbedUrl("https://www.youtube.com/watch?v=abc123xyz");
		ads.setNewDescription("Test Description");
		ads.addVideo();
		
		assertEquals(initialSize + 1, ads.getVideoList().size());

		Video added = ads.getVideoList().get(ads.getVideoList().size() - 1);
		assertEquals("Test Title", added.getTitle());
		assertEquals("https://www.youtube.com/embed/abc123xyz", added.getEmbedUrl());
		assertEquals("Test Description", added.getDescription());
	}

	@Test
	public void testAddVideoMissingTitle() {
		ads.setNewTitle("");
		ads.setNewEmbedUrl("https://youtu.be/abc123xyz");
		ads.setNewDescription("Some Description");
		ads.addVideo();

		assertEquals(1, ads.getVideoList().size()); 
	}

	@Test
	public void testInvalidUrlIsRejected() {

		ads.setNewTitle("Invalid URL Test Video");
		ads.setNewEmbedUrl("https://invalidsite.com/video?id=xyz");
		ads.setNewDescription("Some Description");
		ads.addVideo();

		assertEquals(1, ads.getVideoList().size());
	}

	@Test
	public void testAddValidImage() {
		int initialSize = ads.getImageList().size();

		ads.setNewTitle("Sample Image");
		ads.setNewDescription("Description 1");
		ads.setUploadedFileName("sunflower.jpeg");

		ads.addImage(ads.getUploadedFileName());

		assertEquals(initialSize + 1, ads.getImageList().size());

		Image added = ads.getImageList().get(ads.getImageList().size() - 1);
		assertEquals("Sample Image", added.getImageTitle());
		assertEquals("Description 1", added.getImageDescription());
		assertEquals("sunflower.jpeg", added.getFileName());

		assertEquals("", ads.getNewTitle());
		assertEquals("", ads.getNewDescription());
		assertEquals("", ads.getUploadedFileName());
	}

	@Test
	public void testAddImageWithMissingFields() {
		int initialSize = ads.getImageList().size();

		ads.setNewTitle(""); 
		ads.setNewDescription("");  
		ads.setUploadedFileName(""); 

		ads.addImage(ads.getUploadedFileName());

		assertEquals(initialSize, ads.getImageList().size()); 
	}

	@Test
	public void testUpdateImage() {
	    Image originalImage = new Image();
	    originalImage.setImageTitle("Original Title");
	    originalImage.setImageDescription("Original Description");
	    originalImage.setFileName("test.png");

	    ads.setImageList(new ArrayList<>());
	    ads.getImageList().add(originalImage);
	    ads.setSelectedImage(ads.getImageList().get(0));
	    ads.onImageSelect();

	    Image updateImage = new Image();
	    updateImage.setImageTitle("Updated Title");
	    updateImage.setImageDescription("Updated Description");
	    updateImage.setFileName("test.png");
	    ads.setNewImage(updateImage);

	    ads.updateImage();

	    Image updated = ads.getImageList().get(0);
	    assertEquals("Updated Title", updated.getImageTitle());
	    assertEquals("Updated Description", updated.getImageDescription());
	    
	}

	@Test
	public void testUpdateVideo() {
	    Video originalVideo = new Video();
	    originalVideo.setTitle("Original Title");
	    originalVideo.setEmbedUrl("https://youtu.be/fvyBCesuxMM");
	    originalVideo.setDescription("Original Description");

	    ads.setVideoList(new ArrayList<>());
	    ads.getVideoList().add(originalVideo);
	    
	    ads.setSelectedVideo(originalVideo); 
	    ads.onVideoSelect();

	    Video updatedVideoData = new Video();
	    updatedVideoData.setTitle("Updated Title");
	    updatedVideoData.setEmbedUrl("https://youtu.be/qn1M8Kyj5WM");
	    updatedVideoData.setDescription("Updated Description");
	    ads.setNewVideo(updatedVideoData);

	    ads.updateVideo();

	    Video updated = ads.getVideoList().get(0);
	    assertEquals("Updated Title", updated.getTitle());
	    assertEquals("Updated Description", updated.getDescription());
	}
	
	@Test
	public void testGetCarouselItems() {
	    Video video1 = new Video("Video 1", "https://www.youtube.com/embed/abc123", "Description 1");
	    Video video2 = new Video("Video 2", "https://www.youtube.com/embed/def456", "Description 2");
	   
	    Image image1 = new Image("Image 1", "Image Description 1", "image1.jpg");
	    Image image2 = new Image("Image 2", "Image Description 2", "image2.png");
	    
	    ads.getVideoList().add(video1);
	    ads.getVideoList().add(video2);
	    ads.getImageList().add(image1);
	    ads.getImageList().add(image2);
	
	    ArrayList<Object> carouselItems = ads.getCarouselItems();
	
	    assertEquals(4, carouselItems.size());
	   
	    assertEquals(video1, carouselItems.get(0));
	    assertEquals(video2, carouselItems.get(1));
	    assertEquals(image1, carouselItems.get(2));
	    assertEquals(image2, carouselItems.get(3));
	
	    assertTrue(ads.isVideo(carouselItems.get(0)));
	    assertTrue(ads.isVideo(carouselItems.get(1)));
	    assertTrue(ads.isImage(carouselItems.get(2)));
	    assertTrue(ads.isImage(carouselItems.get(3)));
	}

	@Test
	public void testGetCarouselItemsEmpty() {
	    ArrayList<Object> carouselItems = ads.getCarouselItems();
	    assertEquals(0, carouselItems.size());
	}

	@Test
	public void testGetCarouselItemsOnlyVideos() {
	    Video video = new Video("Test Video", "https://www.youtube.com/embed/test123", "Test Description");
	    ads.getVideoList().add(video);
	    
	    ArrayList<Object> carouselItems = ads.getCarouselItems();
	    assertEquals(1, carouselItems.size());
	    assertTrue(ads.isVideo(carouselItems.get(0)));
	}

	@Test
	public void testGetCarouselItemsOnlyImages() {
	    Image image = new Image("Test Image", "Test Description", "test.jpg");
	    ads.getImageList().add(image);
	    
	    ArrayList<Object> carouselItems = ads.getCarouselItems();
	    assertEquals(1, carouselItems.size());
	    assertTrue(ads.isImage(carouselItems.get(0)));
	}
}

