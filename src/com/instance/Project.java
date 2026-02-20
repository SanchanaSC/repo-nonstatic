package com.instance;

public class Project {

	String  employeename;
	static String projectName="AI powered career guidance system";
	void show() {
		System.out.println("Employee:"+employeename);
		System.out.println("Project:"+projectName);
	}
	public static void main(String[] args) {
		Project p = new Project();
		p.employeename="Amrutha";
		p.show();

	}

}
