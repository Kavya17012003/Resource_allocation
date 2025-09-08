package com.resource_allocation.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Sprint {
	 private int sprintId;
	   
	    private String name;
	    private LocalDate startDate;
	    private LocalDate endDate;
	    private String goal;
	    private Project project;
	    private List<Task> tasks = new ArrayList<>();  
	    public List<Task> getTasks() { return tasks; }
	    
		public Sprint(int sprintId, String name, LocalDate startDate, LocalDate endDate, String goal, Project project) {
			super();
			this.sprintId = sprintId;
			this.name = name;
			this.startDate = startDate;
			this.endDate = endDate;
			this.goal = goal;
			this.project = project;
		}
		 
		public Project getProject() {
			return project;
		}
 
		public void setProject(Project project) {
			this.project = project;
		}

		public Sprint() {
			 
		}
		public int getSprintId() {
			return sprintId;
		}
		public void setSprintId(int sprintId) {
			this.sprintId = sprintId;
		}
		 
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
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
		public String getGoal() {
			return goal;
		}
		public void setGoal(String goal) {
			this.goal = goal;
		}

		public int getId() {
			return sprintId;
		}

		 
			
		 
	    
	    

}
