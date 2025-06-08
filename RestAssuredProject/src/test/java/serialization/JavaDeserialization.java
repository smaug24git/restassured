package serialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JavaDeserialization {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {

   ObjectMapper objM= new ObjectMapper();
   project Pobj = objM.readValue(new File("./jsonserialization.json"), project.class);
   
   System.out.println(Pobj.getProjectName());
   System.out.println(Pobj.getCreatedBy());
   System.out.println(Pobj.getStatus());
   System.out.println(Pobj.getTeamsize());

	}

}
