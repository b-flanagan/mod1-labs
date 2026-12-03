package lab12;

import java.util.ArrayList;

public class Manager extends Employee {
	ArrayList<Employee> employees = new ArrayList<>();
	
	public Manager(String name, String jobTitle) {
		super(name, jobTitle);
	}
	
	public void addEmployee(Employee emp) {
		employees.add(emp);
	}
	
	public ArrayList<Employee> getEmployees(){
		return employees;
	}
	
	@Override
	public String getInfo() {
		String info = super.getInfo();
		info += "Employees:\n";
		for (Employee emp : employees) {
			info += emp.getInfo();
		}
		return info;
	}
	
}
