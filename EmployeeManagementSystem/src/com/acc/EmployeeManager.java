package com.acc;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.acc.model.Employee;
import com.acc.service.OperableImp1;

public class EmployeeManager {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		OperableImp1 object = new OperableImp1();
		Employee emp;
		int ch;
		do {
			System.out.println("1. Display All Records ");
			System.out.println("2. find Employee");
			System.out.println("3. Add new Employee");
			System.out.println("4. Delete Employee");
			System.out.println("Enter choice >>> ");
			int choice = sc.nextInt();
			switch(choice) {
			case 1:
				List<Employee> ll = new ArrayList<Employee>();
				ll = object.findAll();
				for(Employee employee : ll) {
					System.out.println(employee);
				}
				break;
			case 2:
				System.out.println("Enter Employee id : ");
				int id = sc.nextInt();
				emp = object.find(id);
				System.out.println(emp);
				break;
			case 3:
				emp = new Employee(100,23,"Tejandra","Patil",50000.0f);
				object.add(emp);
				break;
			case 4: System.out.println("Module not developed"); break;
			default:
				System.out.println("Exiting");
				break;
				
			}
			
			System.out.println("Do you want to continue... (1/0) :");
			ch = sc.nextInt();
		}while(ch==1);
		
		

	}

}
