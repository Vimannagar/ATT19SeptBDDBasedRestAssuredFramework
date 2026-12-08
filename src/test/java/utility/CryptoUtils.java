package utility;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

public class CryptoUtils {
	
	static String key = "1234567890123456";
	public static String encryptData(String data) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException
	{
		Cipher c = Cipher.getInstance("AES");
		
		c.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(key.getBytes(), "AES"));
		
		String encryptedValue = Base64.getEncoder().encodeToString(c.doFinal(data.getBytes()));
	
		return encryptedValue;
	
	}
	
	
	public static String decryptData(String data) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException
	{
		Cipher c = Cipher.getInstance("AES");
		
		c.init(Cipher.DECRYPT_MODE, new SecretKeySpec(key.getBytes(), "AES"));
		
		String decryptedValue  = new String (c.doFinal(Base64.getDecoder().decode(data)));
	
		return decryptedValue;
	
	}
	
	public static void main(String[] args) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
		String value = encryptData("0336b8b8648943698b4498906031e46d");

	System.out.println(value);
	
	System.out.println(decryptData("+OZgGnJZ9yl2KPN2ICT/QNdYiNWthC7UlDFPe4u9XIQFAYegzeWphyy6sJGrc+VT"));
	}

}
