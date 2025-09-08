package com.tus.team6.util;

import javax.faces.application.FacesMessage;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import java.util.Iterator;

public class FacesContextWrapper {

	// Adds a message to a specific component (e.g., input field)
	public void addMessage(String clientId, FacesMessage message) {
		FacesContext context = FacesContext.getCurrentInstance();
		if (context != null) {
			context.addMessage(clientId, message);
		}
	}

	// Adds a global message (not tied to any component)
	public void addGlobalMessage(FacesMessage message) {
		FacesContext context = FacesContext.getCurrentInstance();
		if (context != null) {
			context.addMessage(null, message);
		}
	}

	// Clears all messages from the current context
	public void clearMessages() {
		FacesContext context = FacesContext.getCurrentInstance();
		if (context != null) {
			Iterator<FacesMessage> messages = context.getMessages();
			while (messages.hasNext()) {
				messages.next();
				messages.remove();
			}
		}
	}

	// Returns the current JSF context
	public FacesContext getCurrentInstance() {
		return FacesContext.getCurrentInstance();
	}

	public void invalidateSession() {
	    FacesContext context = FacesContext.getCurrentInstance();
	    if (context != null && context.getExternalContext() != null) {
	        context.getExternalContext().invalidateSession();
	    }
	}

	// Sets a session attribute
	public void setSessionAttribute(String key, Object value) {
		ExternalContext externalContext = getCurrentInstance().getExternalContext();
		if (externalContext != null) {
			externalContext.getSessionMap().put(key, value);
		}
	}

	// Retrieves a session attribute
	public Object getSessionAttribute(String key) {
		ExternalContext externalContext = getCurrentInstance().getExternalContext();
		if (externalContext != null) {
			return externalContext.getSessionMap().get(key);
		}
		return null;
	}
}