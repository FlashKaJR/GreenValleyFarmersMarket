package com.tus.team6;

public class Video {
	private String title;
	private String embedUrl;
	private String description;
	
	public Video( ) {
		title = "";
		embedUrl = "";
		description = "";
	}

	public Video(String title, String embedUrl, String description) {
		this.title = title;
		this.embedUrl = embedUrl;
		this.description = description;
	}

	public String getTitle() {
		return title;
	}

	public String getEmbedUrl() {
		return embedUrl;
	}

	public String getDescription() {
		return description;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setEmbedUrl(String embedUrl) {
		this.embedUrl = embedUrl;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "Video [title=" + title + ", embedUrl=" + embedUrl + ", description=" + description + "]";
	}
	
}
