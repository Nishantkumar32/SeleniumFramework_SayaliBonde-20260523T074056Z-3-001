package Utility;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.nio.Buffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;

public class Encryption {
	
 private static SecretKeySpec secretkey;
 private static byte[] key;
 private static String decryptedString;
 private static String encryptedString;
 private static String keyLocation;
 
/**
 *@name setKey
 *@description set the key
 *@return void
 *@param mykey
 *@author Sayali Bonde
 */
@SuppressWarnings("unused")
private static void setKey(String mykey) throws UnsupportedEncodingException, NoSuchAlgorithmException {
	
	MessageDigest sha= null;
	
	key=mykey.getBytes("UTF-8");
	sha=MessageDigest.getInstance("SHA-1");
	key=sha.digest(key);
	key=Arrays.copyOf(key, 16);
	secretkey=new SecretKeySpec(key,"AES");
	
}

	/**
	 *@name readUserkey
	 *@description  Read key from the key.txt file
	 *@return String || key
	 *@param keylocation || Location of Key.txt
	 *@author Sayali Bonde
	 */
	private static String readUserkey (String keylocation) throws IOException {
		String key =null;
		InputStream fis=new FileInputStream(keylocation);
		
		InputStreamReader fisrdd=new InputStreamReader(fis);
		BufferedReader brReadLog=new BufferedReader(fisrdd);
		
		String str;
		
		while((str=brReadLog.readLine())!=null)
		{
			if(str.toLowerCase().contains("key:"))
			{
				key=str.toLowerCase().split("key:")[1].trim();
				break;
			}
		}
		
		brReadLog.close();
		fis=null;
		return key;
	}
	
	
	public void setKeyFileLocatiob(String keyFileLoc) {
		keyLocation=keyFileLoc;
	}
	
	
	public static String getDecryptedString() {
		return decryptedString;
		
	}
	
	public static String getEncryptedString() {
		return encryptedString;
		
	}
	
	public static  void setEncyptedString(String encryptedString) {
		Encryption.encryptedString=encryptedString;
	}
	
	public static  void setDecyptedString(String decryptedString) {
		Encryption.decryptedString=decryptedString;
	}
	
	
	/**
	 *@name encrypt
	 *@description  Encrypt the String txt
	 *@return String || encrypted text
	 *@param strToEncrypt || Text which to be encrypted
	 *@author Sayali Bonde
	 */
	public static String encrypt(String strToEncrypt) throws NoSuchAlgorithmException, NoSuchPaddingException, KeyException, GeneralSecurityException, GeneralSecurityException, UnsupportedEncodingException
	{
	
		Cipher c=Cipher.getInstance("AES/ECB/PKCS5Padding");
		c.init(Cipher.ENCRYPT_MODE, secretkey);
		setEncyptedString(Base64.encodeBase64String(c.doFinal(strToEncrypt.getBytes("UTF-8"))));
		return Encryption.encryptedString;
	}
	
	/**
	 *@name encrypt
	 *@description  decrypt the String txt
	 *@return String || decrypted text
	 *@param strToDecrypt || Text which to be decrypted
	 *@author Sayali Bonde
	 */
	public static String decrypt(String strToDecrypt) throws NoSuchAlgorithmException, NoSuchPaddingException, KeyException, GeneralSecurityException, GeneralSecurityException, IOException
	{
		Encryption.setKey(Encryption.readUserkey(keyLocation));
		Cipher cipher= Cipher.getInstance("AES/ECB/PKCS5PADDING");
		cipher.init(Cipher.DECRYPT_MODE, secretkey);
		setDecyptedString(new String(cipher.doFinal(Base64.decodeBase64(strToDecrypt))));
		return Encryption.decryptedString;	
	}
	
	/**
	 *@name encrypt
	 *@description  decrypt the String txt
	 *@return String || decrypted text
	 *@param strToDecrypt || Text which to be decrypted
	 *@param keyLocation || Key Location path
	 *@author Sayali Bonde
	 */
	public static String decryptpassword(String strToDecrypt,String keyLocation) throws NoSuchAlgorithmException, NoSuchPaddingException, KeyException, GeneralSecurityException, GeneralSecurityException, IOException
	{
		Encryption.setKey(Encryption.readUserkey(keyLocation));
		Cipher cipher= Cipher.getInstance("AES/ECB/PKCS5PADDING");
		cipher.init(Cipher.DECRYPT_MODE, secretkey);
		setDecyptedString(new String(cipher.doFinal(Base64.decodeBase64(strToDecrypt))));
		return Encryption.decryptedString;	
	}
	
	
	
	public static void main(String[] args) throws IOException, NoSuchPaddingException, KeyException, GeneralSecurityException {
		
		keyLocation=".//key.txt";
		
		final String strToEncryypt="sayali";
		String strPassword=readUserkey(keyLocation);
		Encryption.setKey(strPassword);
		Encryption.encrypt(strToEncryypt.trim());
		String finalencryptedstring =Encryption.getEncryptedString();
		System.out.println(finalencryptedstring);
		
		final String strToDecrypt=finalencryptedstring;
		String strPassword1=readUserkey(keyLocation);
		Encryption.setKey(strPassword1);
		Encryption.decrypt(strToDecrypt.trim());
		System.out.println(Encryption.getDecryptedString());
		
		
	}
	
	}
