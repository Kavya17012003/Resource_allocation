package com.resource_allocation.utility;

import java.util.Scanner;

import com.resource_allocation.service.ProjectService;
import com.resource_allocation.service.ProjectServiceImpl;

public class ResourceAllocationUtility {

	public static void main(String[] args) {
		ProjectService projectService =new ProjectServiceImpl();
		char menuChoice;
		Scanner scanner = new Scanner(System.in);
		do {
			
		
		System.out.println("enter the projectId:");
		projectService.getProjectDetails();
		System.out.println("\nDo you want to continue(y/n)");
		menuChoice = scanner.next().charAt(0);
		} while (menuChoice == 'y');
	}
}
