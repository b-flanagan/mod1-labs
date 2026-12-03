package lab12;

import java.util.ArrayList;

public class SkilledWorker extends Employee {
	ArrayList<String> skills = new ArrayList<>();
	
	public SkilledWorker(String name, String jobTitle) {
		super(name, jobTitle);	
	}
	
	public void addSkill(String skill) {
		skills.add(skill);
	}
	
	public ArrayList<String> getSkills(){
		return skills;
	}
	
	@Override
	public String getInfo() {
		String info = super.getInfo();
		info += "Skills: ";
		for (String skill : skills) {
			info += skill + ", ";
		}
		System.out.println();
		return info;
	}
	
}
