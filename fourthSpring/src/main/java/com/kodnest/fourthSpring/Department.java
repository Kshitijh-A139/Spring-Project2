package com.kodnest.fourthSpring;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Department {
	int did;
	String dname;
	
	public Department() {
		// TODO Auto-generated constructor stub
	}

	
	// CONSTRUCTOR INJECTION
	@Autowired
	public Department(@Value("${dept.id}") int did, @Value("${dept.name}") String dname) {
		super();
		this.did = did;
		this.dname = dname;
	}

	public int getDid() {
		return did;
	}

	public void setDid(int did) {
		this.did = did;
	}

	public String getDname() {
		return dname;
	}

	public void setDname(String dname) {
		this.dname = dname;
	}

	@Override
	public String toString() {
		return "Department [did=" + did + ", dname=" + dname + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(did, dname);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Department other = (Department) obj;
		return did == other.did && Objects.equals(dname, other.dname);
	}
	
	
}
