package com.example.demo;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="dockercomposecse")

public class cseEntity {
	@Column
	@Id
	public int id;
	@Column
	public String name;
	@Column
	public String college;
	@Column
	public String branch;
	@Column
	public String city;
	@Id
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
	public String getCollege() {
		return college;
	}
	public void setCollege(String college) {
		this.college = college;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public cseEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "cseEntity [id=" + id + ", name=" + name + ", college=" + college + ", branch=" + branch + ", city="
				+ city + ", getId()=" + getId() + ", getName()=" + getName() + ", getCollege()=" + getCollege()
				+ ", getBranch()=" + getBranch() + ", getCity()=" + getCity() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	public cseEntity(int id, String name, String college, String branch, String city) {
		super();
		this.id = id;
		this.name = name;
		this.college = college;
		this.branch = branch;
		this.city = city;
	}

}
