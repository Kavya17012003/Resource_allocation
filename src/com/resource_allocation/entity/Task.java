package com.resource_allocation.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Task {
	private int taskId; 
    private String title;
    private String description;
    private String roleRequired;
    private String status;
    private String priority;
    private LocalDate startDate;
    private LocalDate endDate;
    private ResourceAllocation resourceAllocation;
    private Sprint sprint;
    private List<Employee> assignedEmployees = new ArrayList<>();
    
	public List<Employee> getAssignedEmployees() {
		return assignedEmployees;
	}

	public void setAssignedEmployees(List<Employee> assignedEmployees) {
		this.assignedEmployees = assignedEmployees;
	}

	public Task(int taskId, String title, String description, String roleRequired, String status, String priority,
			LocalDate startDate, LocalDate endDate, ResourceAllocation resourceAllocation, Sprint sprint) {
		super();
		this.taskId = taskId;
		this.title = title;
		this.description = description;
		this.roleRequired = roleRequired;
		this.status = status;
		this.priority = priority;
		this.startDate = startDate;
		this.endDate = endDate;
		this.resourceAllocation = resourceAllocation;
		this.sprint = sprint;
	}
 
	public Task() {
	 
	}
	public int getTaskId() {
		return taskId;
	}
	public void setTaskId(int taskId) {
		this.taskId = taskId;
	}
	 
	public Sprint getSprint() {
		return sprint;
	}

	public void setSprint(Sprint sprint) {
		this.sprint = sprint;
	}

	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getRoleRequired() {
		return roleRequired;
	}
	public void setRoleRequired(String roleRequired) {
		this.roleRequired = roleRequired;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getPriority() {
		return priority;
	}
	public void setPriority(String priority) {
		this.priority = priority;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public ResourceAllocation getResourceAllocation() {
		return resourceAllocation;
	}
	public void setResourceAllocation(ResourceAllocation resourceAllocation) {
		this.resourceAllocation = resourceAllocation;
	}   

}
