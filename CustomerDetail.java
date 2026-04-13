package com.module;

import javax.persistence.CascadeType;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "Cust_Detail")
public class CustomerDetail {
	
	@Id
	@Column
	private int cid;
	@Column
	private String email;
	@Column
	private int phono;
	@Column
	private String address;
	
	public CustomerDetail() {
		
	}
	
	@OneToOne(mappedBy = "customerDetail", cascade = CascadeType.ALL)
	private Customer customer;

	public CustomerDetail(int cid, String email, int phono, String address) {
		super();
		this.cid = cid;
		this.email = email;
		this.phono = phono;
		this.address = address;
	}

	@Override
	public String toString() {
		return "CustomerDetail [cid=" + cid + ", email=" + email + ", phono=" + phono + ", address=" + address + "]";
	}

	
	public int getCid() {
		return cid;
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getPhono() {
		return phono;
	}

	public void setPhono(int phono) {
		this.phono = phono;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	
	
	

}
