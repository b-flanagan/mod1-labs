package lab12;

public class Program {

	public static void main(String[] args) {
		Manager manager = new Manager("James", "Manager");
		
		Employee emp1 = new Employee("Brent", "Software Engineer");
		Employee emp2 = new Employee("Taylor", "Software Engineer");
		
		SkilledWorker emp3 = new SkilledWorker("Lewis", "Software Engineer");
		emp3.addSkill("AI");
		
		manager.addEmployee(emp1);
		manager.addEmployee(emp2);
		manager.addEmployee(emp3);
		
		System.out.println(manager.getInfo());
		

	}

}
