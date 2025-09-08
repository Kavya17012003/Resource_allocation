package com.resource_allocation.dao;

import java.sql.Connection;
import java.util.List;

import com.resource_allocation.entity.Project;

public interface ProjectDAO {
	   List<Project> getProjectDetails(int projectId, Connection connection) ; 
	
}
