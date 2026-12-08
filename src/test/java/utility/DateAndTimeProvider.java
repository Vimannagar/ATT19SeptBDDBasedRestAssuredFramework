package utility;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DateAndTimeProvider {
	
	
	public static String getCurrentDateAndTimeValue()
	{
		LocalTime time = LocalTime.now();
		
		LocalDate date = LocalDate.now();
		
		System.out.println(time);
		
		String timeValue = time.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
	
		String value = date + "_"+timeValue;
		
		System.out.println(value);
		
		return value;
	
	}
	


}
