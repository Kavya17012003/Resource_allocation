package com.resource_allocation.entity;

public class Employee {

	 private int employeeId;
	    private String name;
	    private String email;
	    private String designation;
	    private Department department;
	    
		public Employee(int employeeId, String name, String email, String designation, Department department) {
			super();
			this.employeeId = employeeId;
			this.name = name;
			this.email = email;
			this.designation = designation;
			this.department = department;
		}
 
		public Department getDepartment() {
			return department;
		}


		public void setDepartment(Department department) {
			this.department = department;
		}


		public Employee() {
			// TODO Auto-generated constructor stub
		}

		public int getEmployeeId() {
			return employeeId;
		}

		public void setEmployeeId(int employeeId) {
			this.employeeId = employeeId;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		@Override
		public String toString() {
			return "Employee [employeeId=" + employeeId + ", name=" + name + ", email=" + email + ", designation="
					+ designation + ", department=" + department + "]";
		}


		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getDesignation() {
			return designation;
		}

		public void setDesignation(String designation) {
			this.designation = designation;
		}

		 
	    
}
