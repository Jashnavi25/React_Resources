package com.klef.springboot.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="user_table")
public class User 
{
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name="student_id")
  private int id;
  @Column(name="student_name",length = 50,nullable=false)
  private String name;
  @Column(name="student_gender",length = 10,nullable=false)
  private String gender;
  @Column(name="student_email",length = 50,nullable=false,unique=true)
  private String email;
  @Column(name="student_contact",length = 20,nullable=false,unique=true)
  private String contact;
  @Column(name="student_location",length = 50,nullable=false)
  private String location;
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
  public String getGender() {
	return gender;
  }
  public void setGender(String gender) {
	this.gender = gender;
  }
  public String getEmail() {
	return email;
  }
  public void setEmail(String email) {
	this.email = email;
  }
  public String getContact() {
	return contact;
  }
  public void setContact(String contact) {
	this.contact = contact;
  }
  public String getLocation() {
	return location;
  }
  public void setLocation(String location) {
	this.location = location;
  }
  @Override
  public String toString() {
	return "User [id=" + id + ", name=" + name + ", gender=" + gender + ", email=" + email + ", contact=" + contact
			+ ", location=" + location + "]";
  }  
}
