package serialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class NFSgames implements Serializable{
	String name;
	int level;
	long score;
	int life;
	public NFSgames(String name, int level, long score, int life) {
		super();
		this.name = name;
		this.level = level;
		this.score = score;
		this.life = life;
	}
}

public class JavaSerialization {
	
	public static void main(String[] args) throws IOException {
		
		NFSgames user1obj= new NFSgames("sanu",15,34000,2);
		
		FileOutputStream fos= new FileOutputStream("./jserialization.txt");
		//java object====> binary data
		ObjectOutputStream obj= new ObjectOutputStream(fos);
		obj.writeObject(user1obj);
		
	}

}
