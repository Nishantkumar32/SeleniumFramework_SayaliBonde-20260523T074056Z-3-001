
package Reports;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.log4j.Logger;
import org.apache.log4j.PatternLayout;
import org.apache.log4j.RollingFileAppender;

public class LogListner {

	public static Logger logger;
	static String foldername;
	
	public LogListner(String classname) {
		try{
		 logger=generateLogger(classname);
		}
		catch(Exception e) {}
	}
	
	/**
	 *@name generateLogger
	 *
	 *@description Generate the logger
	 *@return Logger || Logger instance
	 *@param classname || Class name for which logger is getting generated
	 *@author SayaliBonde
	 */
	 private static Logger generateLogger (String classname) {
		
		logger=Logger.getLogger(classname);
		logger.removeAllAppenders();
		
		PatternLayout patternlayout= new PatternLayout("(%d{HH:mm:ss}) %m%n");
		RollingFileAppender fileapp= new RollingFileAppender();
		foldername=generateFoldername ();
		fileapp.setFile(generateFullLogDirectoryPath(foldername)+"//log.txt");
		fileapp.setLayout(patternlayout);
		//fileapp.setThreshold(Level.toLevel(0));
		fileapp.setAppend(true);
		fileapp.activateOptions();
		logger.addAppender(fileapp);
		return logger;
		
	 }
	
	/**
	 *@name getfolderName
	 *
	 *@description Get Log Folder name
	 *@return  String || Folder Name
	 *@param
	 *@author SayaliBonde
	 */
	 public static String getfolderName() {
		return foldername;
	 }
	
	
	/**
	 *@name generateFoldername
	 *
	 *@description Get Log Folder name with Date and Current Timestamp
	 *@return  String || Folder Name
	 *@param
	 *@author SayaliBonde
	 */
	  public static String generateFoldername () {
		
		String logfolder=null;
		
		SimpleDateFormat sdf= new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss");
		Date date= new Date();
		 
		logfolder=sdf.format(date).toString();
		return logfolder;	
	  }
	
	
	/**
	 *@name generateFullLogDirectoryPath
	 *
	 *@description create the Log folder
	 *@return  String || Folder Name
	 *@param
	 *@author SayaliBonde
	 */
	  public static String generateFullLogDirectoryPath (String foldername) {
		String path=".//Log//"+foldername;
		File dir= new File(path);
		dir.mkdir();
		
		return path;
		
	 }



}
