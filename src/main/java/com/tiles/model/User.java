package com.tiles.model;

import org.springframework.web.multipart.MultipartFile;

public class User {
	private int id;
	private String name;
  private String mobile;
  private String email;
  // File Upload
  private MultipartFile profileImage;
  // For DB image data
  private byte[] imageData;
  
  
  public int getId() {
	return id;
  }
  public void setId(int id) {
	this.id = id;
  }
  public String getName() {
	return name;
  }
  public void setName(String name) {
	this.name = name;
  }
  public String getMobile() {
	return mobile;
  }
  public void setMobile(String mobile) {
	this.mobile = mobile;
  }
  public String getEmail() {
	return email;
  }
  public void setEmail(String email) {
	this.email = email;
  }
  public MultipartFile getProfileImage() {
	return profileImage;
  }
  public void setProfileImage(MultipartFile profileImage) {
	this.profileImage = profileImage;
  }
  public byte[] getImageData() {
	return imageData;
  }
  public void setImageData(byte[] imageData) {
	this.imageData = imageData;
  }
	 
	
}
