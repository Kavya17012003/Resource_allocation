package com.resource_allocation.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.resource_allocation.entity.Department;
import com.resource_allocation.entity.Employee;
import com.resource_allocation.entity.Project;
import com.resource_allocation.entity.Sprint;
import com.resource_allocation.entity.Task;

public class ProjectDAOImpl implements ProjectDAO {
	/**
	 * Function to get all details about a project
	 */
	public List<Project> getProjectDetails(int projectId, Connection connection) {
	    List<Project> projectList = new ArrayList<>();

	    String query = "SELECT \n" +
	                   "    p.id AS project_id, p.name AS project_name, p.description, p.status,p.start_date as project_start_date,p.end_date as project_end_date,\n" +
	                   "    s.sprint_id, s.name AS sprint_name, s.goal ,s.start_date as sprint_start_date,s.end_date as sprint_end_date,\n" +
	                   "    t.task_id, t.title, t.role_required, t.status AS task_status,\n" +
	                   "    e.employee_id, e.name AS assigned_employee, e.designation,\n" +
	                   "    d.id AS dept_id, d.name AS dept_name\n" +
	                   "FROM project p\n" +
	                   "LEFT JOIN sprint s ON p.id = s.project_id\n" +
	                   "LEFT JOIN task t ON s.sprint_id = t.sprint_id\n" +
	                   "LEFT JOIN resource_allocation ra ON t.task_id = ra.task_id\n" +
	                   "LEFT JOIN employee e ON ra.employee_id = e.employee_id\n" +
	                   "LEFT JOIN department d ON e.dept_id = d.id\n" +
	                   "WHERE p.id = ?\n" +
	                   "ORDER BY p.id, s.sprint_id, t.task_id, e.employee_id;";

	    try (PreparedStatement ps = connection.prepareStatement(query)) {
	        ps.setInt(1, projectId);
	        ResultSet resultSet = ps.executeQuery();
	        Project project = null;
	        Sprint sprint = null;
	        Task task = null;

	        while (resultSet.next()) {
	            int projId = resultSet.getInt("project_id");
	            if (project == null || project.getId() != projId) {
	                project = new Project();
	                project.setId(projId);
	                project.setName(resultSet.getString("project_name"));
	                project.setDescription(resultSet.getString("description"));
	                project.setStatus(resultSet.getString("status"));
	                project.setStartDate(resultSet.getDate("project_start_date").toLocalDate());
	                project.setEndDate(resultSet.getDate("project_end_date").toLocalDate());
	                projectList.add(project);
	                sprint = null;
	            }

	            int sprintId = resultSet.getInt("sprint_id");
	            if (!resultSet.wasNull() && (sprint == null || sprint.getSprintId() != sprintId)) {
	                sprint = new Sprint();
	                sprint.setSprintId(sprintId);
	                sprint.setName(resultSet.getString("sprint_name"));
	                sprint.setGoal(resultSet.getString("goal"));
	                sprint.setStartDate(resultSet.getDate("sprint_start_date").toLocalDate());
	                sprint.setEndDate(resultSet.getDate("sprint_end_date").toLocalDate());
	                sprint.setProject(project); 
	                project.getSprints().add(sprint);
	                task = null;
	            }

	            int taskId = resultSet.getInt("task_id");
	            if (!resultSet.wasNull() && (task == null || task.getTaskId() != taskId)) {
	                task = new Task();
	                task.setTaskId(taskId);
	                task.setTitle(resultSet.getString("title"));
	                task.setRoleRequired(resultSet.getString("role_required"));
	                task.setStatus(resultSet.getString("task_status"));
	                if (sprint != null) {
	                    task.setSprint(sprint); 
	                    sprint.getTasks().add(task);
	                }
	            }
 
	            int empId = resultSet.getInt("employee_id");
	            if (!resultSet.wasNull() && task != null) {
	                Employee emp = new Employee();
	                emp.setEmployeeId(empId);
	                emp.setName(resultSet.getString("assigned_employee"));  
	                emp.setDesignation(resultSet.getString("designation"));

	                Department dept = new Department();
	                dept.setDeptId(resultSet.getInt("dept_id"));
	                dept.setDeptName(resultSet.getString("dept_name"));

	                emp.setDepartment(dept);
	                task.getAssignedEmployees().add(emp);
	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return projectList;
	}

}
