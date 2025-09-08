package com.tus.team6;
public class Image{
		private String imageTitle;
		private String imageDescription;
		private String fileName;
		

		public Image() {
			imageTitle = "";
			imageDescription = "";
			fileName = "";
		}
		public Image(String imageTitle, String imageDescription,String fileName) {
			super();
			this.imageTitle = imageTitle;
			this.imageDescription = imageDescription;
			this.fileName = fileName;
		}
		public String getImageTitle() {
			return imageTitle;
		}
		public void setImageTitle(String imageTitle) {
			this.imageTitle = imageTitle;
		}
		public String getImageDescription() {
			return imageDescription;
		}
		public void setImageDescription(String imageDescription) {
			this.imageDescription = imageDescription;
		}
		public String getFileName() { 
			return fileName;
		}
		public void setFileName(String fileName) { 
			this.fileName = fileName; 
		}
		@Override
		public String toString() {
			return "Image [imageTitle=" + imageTitle + ", imageDescription=" + imageDescription + ", fileName="
					+ fileName + "]";
		}
		
	}

