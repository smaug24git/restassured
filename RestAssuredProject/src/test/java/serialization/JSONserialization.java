package serialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

class project{
	private String projectName;
	private String createdBy;
	private int teamsize;
	private String status;
	public project(String projectName, String createdBy, int teamsize, String status) {
		super();
		this.projectName = projectName;
		this.createdBy = createdBy;
		this.teamsize = teamsize;
		this.status = status;
	}
	
	private project() {
		
	}
	public String getProjectName() {
		return projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public int getTeamsize() {
		return teamsize;
	}
	public void setTeamsize(int teamsize) {
		this.teamsize = teamsize;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	
}


public class JSONserialization {
	
	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		
		project pobj= new project("orange", "sanu", 10, "created");
		
		ObjectMapper objM= new ObjectMapper();
		objM.writeValue(new File("./jsonserialization.json"), pobj);
		
		
	}

}
