package ConfigUtil;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Properties;

import Utility.Encryption;

/**
 * @author Sayali Bonde
 *
 */
public class ConfigRead {
	
	
	private static final String CONFIG_PATH_Key = ".//config.properties";
	public static String browser="IE";
	public static String application ="";
	public static String baseurl ="";
	public static String username ="";
	public static String password ="";
	public static String keylocation ="";
	
	public static HashMap<String,String> config;
	static Properties configfile;
	Encryption encrpt = new Encryption();
	
	/* Static initializer block */
	/*
	 * static { builddefaultConfiguration(); }
	 */
	
	/**
	 *@name builddefaultConfiguration
	 *
	 *@description Update the HashMap<String,String> config with default values
	 *@return void
	 *@param 
	 *@author SayaliBonde
	 */
	public static HashMap<String,String> builddefaultConfiguration(){
		loadConfigurationFile();
		try {
			config= new HashMap<String,String>();
			config.put("env.browser", configfile.getProperty("env.browser"));
			config.put("env.application", configfile.getProperty("env.application"));
			config.put("env.baseurl", configfile.getProperty("env.baseurl"));
			config.put("env.username", configfile.getProperty("env.username"));
			
			config.put("env.keylocation", configfile.getProperty("env.keylocation"));
			String decrptedpass=Encryption.decryptpassword(configfile.getProperty("env.password"),configfile.getProperty("env.keylocation"));
			config.put("env.password", decrptedpass);
			System.out.println(config);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return config;
	}
	
	
	/**
	 *@name loadConfigurationFile
	 *
	 *@description read config.properties file into Properties variable
	 *@return void
	 *@param 
	 *@author SayaliBonde
	 * 
	 */
	public static void loadConfigurationFile(){
		configfile= new Properties();
		try {
			FileInputStream input = new FileInputStream(CONFIG_PATH_Key);
			configfile.load(input);
			input.close();
		}
		catch(IOException e) {
			e.printStackTrace();
		}
	}

}
