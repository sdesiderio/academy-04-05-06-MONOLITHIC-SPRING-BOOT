package com.sys.exception;

import java.time.LocalDateTime;

/*
 * Creiamo una classe con delle proprietà
 * specifiche per costruire un JSON di 
 * risposta al client nel quale siano
 * contenule le informazioni dell'eccezione
 */
public class ErrorMessage {
	
	private LocalDateTime timestamp;
	private int status;
	private String message;
	
	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	protected ErrorMessage() {
		
	}
	
	public ErrorMessage(LocalDateTime timestamp, int status, String message) {
		
		this.timestamp = timestamp;
		this.status = status;
		this.message = message;
	}
	
	
}
