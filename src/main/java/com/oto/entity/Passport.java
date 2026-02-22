package com.oto.entity;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
public class Passport {
	@Id
	private Long passportNo;
	//Temporal type is a enum type with some Date,Time,TimeStamp or something it is used
	//specify date or calender persist on Class
	@Temporal(TemporalType.DATE)
	private Date expireDate;
	
	public Long getPassportNo() {
		return passportNo;
	}
	public void setPassportNo(Long passportNo) {
		this.passportNo = passportNo;
	}
	public Date getExpireDate() {
		return expireDate;
	}
	public void setExpireDate(Date expireDate) {
		this.expireDate = expireDate;
	}
	
	

}
