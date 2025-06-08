package complexJSON_and_POJO_class;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

class project {

	String projectName;

	String projectstatus;

	int teamsize;

	List<String> teammember;

	Projectmanager projectmanager;
	
	

	public project(String projectName, String projectstatus, int teamsize, List<String> teammember,
			Projectmanager projectmanager) {
		super();
		this.projectName = projectName;
		this.projectstatus = projectstatus;
		this.teamsize = teamsize;
		this.teammember = teammember;
		this.projectmanager = projectmanager;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectstatus(String projectstatus) {
		this.projectstatus = projectstatus;
	}

	public String getProjectstatus() {
		return projectstatus;
	}

	public void setTeamsize(int teamsize) {
		this.teamsize = teamsize;
	}

	public int getTeamsize() {
		return teamsize;
	}

	public void setTeammember(List<String> teammember) {
		this.teammember = teammember;
	}

	public List<String> getTeammember() {
		return teammember;
	}

	public void setProjectmanager(Projectmanager projectmanager) {
		this.projectmanager = projectmanager;
	}

	public Projectmanager getProjectmanager() {
		return projectmanager;
	}

}

class Projectmanager {

	String name;

	String empid;
	
	

	public Projectmanager(String name, String empid) {
		super();
		this.name = name;
		this.empid = empid;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setEmpid(String empid) {
		this.empid = empid;
	}

	public String getEmpid() {
		return empid;
	}

}

public class ComplexJSON {

	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		
		List<String> teammember= new ArrayList<String>();
		teammember.add("jhon");
		teammember.add("ram");
		teammember.add("david");
		
		Projectmanager pmanagerObj= new Projectmanager("sagar", "tp-01");
		
		project p= new project("orange", "created",10 , teammember, pmanagerObj) ;
		
		ObjectMapper objM= new ObjectMapper();
		objM.writeValue(new File("./project.json"), p);
		
//		System.out.println(p.getProjectName());
//		System.out.println(p.getProjectstatus());
//		System.out.println(p.getTeamsize());
//		System.out.println(p.getTeammember());
//		System.out.println(p.getProjectmanager().getName());
//		System.out.println(p.getProjectmanager().getEmpid());

	}
}
