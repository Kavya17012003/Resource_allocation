package com.resource_allocation.entity;

import java.time.LocalDate;

public class ResourceAllocation {
	 private int allocationId;
	    private Task task;
	    private Employee employee;
	    private LocalDate allocationDate;
	    
		public ResourceAllocation(int allocationId, Task task, Employee employee, LocalDate allocationDate) {
			super();
			this.allocationId = allocationId;
			this.task = task;
			this.employee = employee;
			this.allocationDate = allocationDate;
		}
		public int getAllocationId() {
			return allocationId;
		}
		@Override
		public String toString() {
			return "ResourceAllocation [allocationId=" + allocationId + ", task=" + task + ", employee=" + employee
					+ ", allocationDate=" + allocationDate + "]";
		}
		public void setAllocationId(int allocationId) {
			this.allocationId = allocationId;
		}
		public Task getTask() {
			return task;
		}
		public void setTask(Task task) {
			this.task = task;
		}
		public Employee getEmployee() {
			return employee;
		}
		public void setEmployee(Employee employee) {
			this.employee = employee;
		}
		public LocalDate getAllocationDate() {
			return allocationDate;
		}
		public void setAllocationDate(LocalDate allocationDate) {
			this.allocationDate = allocationDate;
		}    

}
