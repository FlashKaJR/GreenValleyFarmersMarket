package com.tus.team6;
import java.io.IOException;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.SessionScoped;

import javax.faces.context.FacesContext;

import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.file.UploadedFile;

import com.tus.team6.util.FacesContextWrapper;

@ManagedBean(name = "fileUploadView")
@SessionScoped
public class FileUploadView implements Serializable {

	private static final long serialVersionUID = 1L;
	private UploadedFile file;

	@ManagedProperty(value = "#{advertisements}")
	private Advertisements advertisements;
	private String fileName;

	private FacesContextWrapper facesContextWrapper = new FacesContextWrapper();

	public void handleFileUpload(FileUploadEvent event) {
		this.file = event.getFile();
		this.fileName = file.getFileName();
		if (file != null) {

			// Save inside your app: /resources/uploads
			String uploadDir = FacesContext.getCurrentInstance()
					.getExternalContext()
					.getRealPath("/resources/uploads");

			try {
				Path uploadPath = Paths.get(uploadDir);
				if (!Files.exists(uploadPath)) {
					Files.createDirectories(uploadPath);
				}

				Path filePath = uploadPath.resolve(fileName);
				Files.write(filePath, file.getContent());

				advertisements.addImage(fileName);

				FacesMessage msg = new FacesMessage("Upload Successful", fileName + " uploaded.");
				facesContextWrapper.addGlobalMessage(msg);
			} catch (IOException e) {
				e.printStackTrace();
				FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Upload Failed", "Could not save file.");
				facesContextWrapper.addGlobalMessage(msg);
			}
		}
	}

	public void setAdvertisements(Advertisements advertisements) {
		this.advertisements = advertisements;
	}

	public UploadedFile getFile() {
		return file;
	}

	public void setFile(UploadedFile file) {
		this.file = file;
	}


	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
}

