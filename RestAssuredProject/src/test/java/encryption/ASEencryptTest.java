package encryption;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import org.testng.annotations.Test;

public class ASEencryptTest {
	
	@Test
	  public void ASEtest () throws InvalidKeyException, IllegalBlockSizeException, BadPaddingException, InvalidAlgorithmParameterException, NoSuchAlgorithmException, NoSuchPaddingException {
		
		String privateKey="Ac03tEam@j!tu_#1";
		
		String name="{\r\n"
				+ "\"projectName\": \"orange\",\r\n"
				+ "\"projectstatus\":\"created\",\r\n"
				+ "\"teamsize\":10,\r\n"
				+ "\"teammember\":[\"jhon\",\"david\", \"stev\"],\r\n"
				+ "\"projectmanager\":{\r\n"
				+ "			\"name\":\"sagar\",\r\n"
				+ "			\"empid\":\"tp01\"\r\n"
				+ "		}\r\n"
				+ "}";
		
		EncryptAndDecryptUtility ed= new EncryptAndDecryptUtility();
		System.out.println(ed.ecrypt(name, privateKey));
		//System.out.println(ed.decrypt("sicm/+qq/KfOzzL/K/fSUQ==",privateKey));
	}

}
