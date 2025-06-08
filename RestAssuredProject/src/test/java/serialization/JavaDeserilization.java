package serialization;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class JavaDeserilization {
	
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		
		FileInputStream fis= new FileInputStream("./jserialization.txt");
		ObjectInputStream obj= new ObjectInputStream(fis);
		NFSgames user1obj = (NFSgames)obj.readObject();
		
		System.out.println((user1obj.name));
		System.out.println((user1obj.level));
		System.out.println((user1obj.score));
		System.out.println((user1obj.life));
		
	}

}
