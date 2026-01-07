package com.qsp.composite_key;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
@Entity
public class Student {
	
	private int sid;
	private int age;
	@EmbeddedId
	
	private CompositeStudent compositeStudent;
	public CompositeStudent getCompositeStudent() {
		return compositeStudent;
	}
	public void setCompositeStudent(CompositeStudent compositeStudent) {
		this.compositeStudent = compositeStudent;
	}
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	

}
