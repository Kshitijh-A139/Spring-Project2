package com.kodnest.sixthSpring;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Department {
	int did;
	String name;
	
	@Autowired
	public void Department(@Value("${did}")int did,@Value("${dname}") String name) {

		this.did = did;
		this.name = name;
	}

	@Override
	public int hashCode() {
		return Objects.hash(did, name);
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
		return did == other.did && Objects.equals(name, other.name);
	}

	@Override
	public String toString() {
		return "Department [did=" + did + ", name=" + name + "]";
	}
	
	
	
	
}
