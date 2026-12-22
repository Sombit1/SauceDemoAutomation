package Utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtils {
	
	public static String getCurrentDateTime() {
		
		SimpleDateFormat formatter= new SimpleDateFormat("dd-mm-yyyy_HH-mm-ss");
		return formatter.format(new Date());
	}

	

}
