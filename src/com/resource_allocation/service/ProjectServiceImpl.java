package com.resource_allocation.service;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

import javax.sql.DataSource;

import com.resource_allocation.dao.ProjectDAO;
import com.resource_allocation.dao.ProjectDAOImpl;
import com.resource_allocation.dbconnection.DBConnectionPool;
import com.resource_allocation.entity.Employee;
import com.resource_allocation.entity.Project;
import com.resource_allocation.entity.Sprint;
import com.resource_allocation.entity.Task;

 

public class ProjectServiceImpl implements ProjectService{

	@Override
	public void getProjectDetails() { 
		Connection connection;
		Scanner scanner = new Scanner(System.in);
		ProjectDAO projectDAO= new ProjectDAOImpl();
		
		DataSource dataSource = DBConnectionPool.getDataSource();
		try
		{
			connection =  dataSource.getConnection();
			int projectId = scanner.nextInt();
			scanner.nextLine();
			List<Project> ProjectList = projectDAO.getProjectDetails(projectId, connection);
			
			if (ProjectList != null && !ProjectList.isEmpty()) {
			    Project project = ProjectList.get(0);

			    System.out.println("PROJECT DETAILS");
			    System.out.println("────────────────────────────");
			    System.out.println("Project Name : " + project.getName());
			    System.out.println("Description  : " + project.getDescription());
			    System.out.println("Status       : " + project.getStatus());
			    System.out.println("Start Date   : " + project.getStartDate());
			    System.out.println("End Date     : " + project.getEndDate());
			    System.out.println();

			    System.out.println(" SPRINTS");
			    System.out.println("────────────────────────────");

			    if (project.getSprints() != null && !project.getSprints().isEmpty()) {
			        int sprintNumber = 1;
			        for (Sprint sprint : project.getSprints()) {
			            System.out.println("\nSprint " + sprintNumber);
			            System.out.println("----------------");
			            System.out.println("  Start Date : " + sprint.getStartDate());
			            System.out.println("  End Date   : " + sprint.getEndDate());

			            if (sprint.getTasks() != null && !sprint.getTasks().isEmpty()) {
			                System.out.println("\n ");

			               
			                System.out.printf("  %-7s | %-25s | %-12s | %-30s%n", "Tasks ", "Title", "Status", "Assignees");
			                System.out.println("  ------------------------------------------------------------------------------------");

			                int taskNumber = 1;
			                for (Task task : sprint.getTasks()) {
			             
			                    String assignees = "None";
			                    if (task.getAssignedEmployees() != null && !task.getAssignedEmployees().isEmpty()) {
			                        assignees = task.getAssignedEmployees().stream()
			                                        .map(Employee::getName)
			                                        .reduce((a, b) -> a + ", " + b)
			                                        .orElse("None");
			                    }
 
			                    System.out.printf("  %-7d | %-25s | %-12s | %-30s%n",
			                            taskNumber, task.getTitle(), task.getStatus(), assignees);

			                    taskNumber++;
			                }
			            }
 else {
			                System.out.println("  No tasks in this sprint.");
			            }
			            System.out.println();  
			            sprintNumber++;
			        }
			    } else {
			        System.out.println("  No sprints for this project.");
			    }

			} else {
			    System.out.println("Project not found.");
			}

			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	

}
