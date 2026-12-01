package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Students
{
	@Id
 private int roll;
 private String name;
 private String mail;
 private String address;
 private int PhoneNumber;
 
 
 public int getRoll() {
	return roll;
 }
 public void setRoll(int roll) {
	this.roll = roll;
 }
 public String getName() {
	return name;
 }
 public void setName(String name) {
	this.name = name;
 }
 public String getMail() {
	return mail;
 }
 public void setMail(String mail) {
	this.mail = mail;
 }
 public String getAddress() {
	return address;
 }
 public void setAddress(String address) {
	this.address = address;
 }
 public int getPhoneNumber() {
	return PhoneNumber;
 }
 public void setPhoneNumber(int phoneNumber) {
	PhoneNumber = phoneNumber;
 }
 
 
 
	
	
}
