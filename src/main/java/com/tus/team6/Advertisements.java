package com.tus.team6;

import java.io.Serializable;
import java.util.ArrayList;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ApplicationScoped;
import javax.faces.bean.ManagedBean;
import com.tus.team6.util.FacesContextWrapper;

@ManagedBean(name = "advertisements")
@ApplicationScoped
public class Advertisements implements Serializable {
	private static final long serialVersionUID = 1L;

	private ArrayList<Video> videoList = new ArrayList<>(); // initialize to avoid NPE
	private ArrayList<Image> imageList = new ArrayList<>();



	// Fields for new video input
	private String newTitle;
	private String newEmbedUrl;
	private String newDescription;
	private boolean showVideoForm = false;
	private boolean showImageForm = false;
	private String uploadedFileName;

	private Image selectedImage;
	private Video selectedVideo;

	private Image newImage = new Image();
	private Video newVideo = new Video();


	public Advertisements() {
	}

	// Getters and setters
	public ArrayList<Video> getVideoList() {
		return videoList;
	}

	public ArrayList<Image> getImageList() {
		return imageList;
	}
	public void setVideoList(ArrayList<Video> videoList) {
		this.videoList = videoList;
	}

	public String getNewTitle() {
		return newTitle;
	}

	public void setNewTitle(String newTitle) {
		this.newTitle = newTitle;
	}

	public String getNewEmbedUrl() {
		return newEmbedUrl;
	}


	public void setNewEmbedUrl(String newEmbedUrl) {
		this.newEmbedUrl = newEmbedUrl;
	}

	public String getNewDescription() {
		return newDescription;
	}

	public void setNewDescription(String newDescription) {
		this.newDescription = newDescription;
	}

	public void setImageList(ArrayList<Image> imageList) {
		this.imageList = imageList;
	}
	public String getUploadedFileName() {
		return uploadedFileName;
	}

	public void setUploadedFileName(String uploadedFileName) {
		this.uploadedFileName = uploadedFileName;
	}

	public boolean isShowVideoForm() {
		return showVideoForm;
	}

	public void setShowVideoForm(boolean showVideoForm) {
		this.showVideoForm = showVideoForm;
	}

	public boolean isShowImageForm() {
		return showImageForm;
	}

	public void setShowImageForm(boolean showImageForm) {
		this.showImageForm = showImageForm;
	}

	public void enableVideoForm() {
		showVideoForm = true;
		showImageForm = false;
	}

	public void enableImageForm() {
		showImageForm = true;
		showVideoForm = false;
	}

	public boolean isVideo(Object item) {
		return item instanceof Video;
	}

	public boolean isImage(Object item) {
		return item instanceof Image;
	}

	public ArrayList<Object> getCarouselItems() {
		ArrayList<Object> combinedItems = new ArrayList<>();
		combinedItems.addAll(videoList);
		combinedItems.addAll(imageList); 
		return combinedItems;
	}

	public void addVideo() {
		FacesContextWrapper wrapper = new FacesContextWrapper();

		boolean hasError = false;

		if (hasError) {
			return;
		}

		if (newTitle == null || newTitle.trim().isEmpty()) {
			wrapper.addMessage("title", new FacesMessage(FacesMessage.SEVERITY_ERROR, "Title is required", null));
			hasError = true;
		}

		if (newEmbedUrl == null || newEmbedUrl.trim().isEmpty()) {
			wrapper.addMessage("url", new FacesMessage(FacesMessage.SEVERITY_ERROR, "Embed URL is required", null));
			hasError = true;
		} else {

		}

		if (newDescription == null || newDescription.trim().isEmpty()) {
			wrapper.addMessage("desc", new FacesMessage(FacesMessage.SEVERITY_ERROR, "Description is required", null));
			hasError = true;
		}

		newEmbedUrl = embedUrl(newEmbedUrl);
		videoList.add(new Video(newTitle, newEmbedUrl, newDescription));
		newTitle = "";
		newEmbedUrl = "";
		newDescription = "";
	}

	public String embedUrl(String link) {

		FacesContextWrapper wrapper = new FacesContextWrapper();

		link = link.trim();

		// Convert standard YouTube link to embed format
		if (link.startsWith("https://www.youtube.com/watch?v=")) {
			String videoId = link.substring(link.indexOf("v=") + 2);
			int ampIndex = videoId.indexOf('&');
			if (ampIndex != -1) {
				videoId = videoId.substring(0, ampIndex); // Remove extra parameters
			}
			link = "https://www.youtube.com/embed/" + videoId;
		}
		// Handles shortened YouTube links
		else if (link.startsWith("https://youtu.be/")) {
			String videoId = link.substring("https://youtu.be/".length());
			int paramIndex = videoId.indexOf('?');
			if (paramIndex != -1) {
				videoId = videoId.substring(0, paramIndex); // Remove extra parameters
			}
			link = "https://www.youtube.com/embed/" + videoId;
		}

		// Final validation on the converted embed link
		if (!link.startsWith("https://www.youtube.com/embed/")) {
			wrapper.addMessage("url", new FacesMessage(FacesMessage.SEVERITY_ERROR, "URL must be a valid YouTube embed link", null));
			return "Error";
		}

		return link;
	}

	public void addImage(String fileName) {
		FacesContextWrapper wrapper = new FacesContextWrapper();

		boolean hasError = false;

		if (newTitle == null || newTitle.trim().isEmpty()) {
			wrapper.addGlobalMessage(new FacesMessage(FacesMessage.SEVERITY_ERROR, "Image title is required", null));
			hasError = true;
		}
		if (newDescription == null || newDescription.trim().isEmpty()) {
			wrapper.addGlobalMessage(new FacesMessage(FacesMessage.SEVERITY_ERROR, "Image description is required", null));
			hasError = true;
		}
		if (fileName == null || fileName.trim().isEmpty()) {
			wrapper.addGlobalMessage(new FacesMessage(FacesMessage.SEVERITY_ERROR, "No image file uploaded", null));
			hasError = true;
		}

		if (hasError) return;

		imageList.add(new Image(newTitle, newDescription, fileName));
		newTitle = "";
		newDescription = "";
		uploadedFileName = "";
	}


	public void onImageSelect() {

		if (selectedImage != null) {
			// Pre-populate the form with selected image data
			newImage.setImageTitle(selectedImage.getImageTitle());
			newImage.setImageDescription(selectedImage.getImageDescription());
			newImage.setFileName(selectedImage.getFileName());
			return;
		}
	}

	public void updateImage() {
		FacesContextWrapper contextWrapper = new FacesContextWrapper();

		if (selectedImage == null) {

			contextWrapper.addGlobalMessage(new FacesMessage(FacesMessage.SEVERITY_WARN,
					"No video selected", "Please select a video to update."));
			return;
		}

		for (Image image : imageList) {
			if (image.getImageTitle().equals(selectedImage.getImageTitle())) {

				image.setImageTitle(newImage.getImageTitle());
				image.setImageDescription(newImage.getImageDescription());

				newImage = new Image();
				contextWrapper.addGlobalMessage(new FacesMessage(FacesMessage.SEVERITY_INFO,
						"Image updated", "The image details were successfully updated."));
				return;
			}
		}
	}

	public Image getSelectedImage() {
		return selectedImage;
	}

	public void setSelectedImage(Image selectedImage) {
		this.selectedImage = selectedImage;

	}

	public Video getSelectedVideo() {
		return selectedVideo;
	}

	public void setSelectedVideo(Video selectedVideo) {
		this.selectedVideo = selectedVideo;
	}

	public void onVideoSelect() {
		if (selectedVideo != null) {
			// Pre-populate the form with selected image data
			newVideo.setTitle(selectedVideo.getTitle());
			newVideo.setDescription(selectedVideo.getDescription());
			newVideo.setEmbedUrl(selectedVideo.getEmbedUrl());
		}
	}

	public void updateVideo(){
		FacesContextWrapper contextWrapper = new FacesContextWrapper();

		if (selectedVideo == null) {
			contextWrapper.addGlobalMessage(new FacesMessage(FacesMessage.SEVERITY_WARN,
					"No video selected", "Please select a video to update."));
			return;


		}
		for (Video video : videoList) {
			if (video.getTitle().equals(selectedVideo.getTitle())) {

				video.setTitle(newVideo.getTitle());
				video.setDescription(newVideo.getDescription());
				video.setEmbedUrl(embedUrl(newVideo.getEmbedUrl()));

				contextWrapper.addGlobalMessage(new FacesMessage(FacesMessage.SEVERITY_INFO,
						"Video updated", "The video details were successfully updated."));


			}
		}
	}

	public Image getNewImage() {
		return newImage;
	}

	public void setNewImage(Image newImage) {
		this.newImage = newImage;
	}

	public Video getNewVideo() {
		return newVideo;
	}

	public void setNewVideo(Video newVideo) {
		this.newVideo = newVideo;
	}
	
}
