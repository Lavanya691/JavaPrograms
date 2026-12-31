package java8;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class DateTimeDemo {
	public static void main(String[] args) {
		LocalDate today = LocalDate.now();
		System.out.println(today);
		
		LocalDate specific = LocalDate.of(2025,7,12);
		System.out.println(specific);
		
		System.out.println("Get year : " + today.getYear());
		System.out.println("Day of month : " + today.getDayOfMonth());
		System.out.println("Month value : " +today.getMonthValue());
		System.out.println("plus days : " +today.plusDays(5));
		System.out.println("minusdays : " +today.minusDays(7));
		System.out.println("Leap year : "+ today.isLeapYear());
		System.out.println("day of year : " +today.getDayOfYear());
		
		
		
		LocalTime timetoday = LocalTime.now();
		System.out.println("Time now : " +timetoday);
		
		
		LocalTime specific2 = LocalTime.of(6,23,12);
		System.out.println("Specified Time : " + specific2);
		
		
		System.out.println(timetoday.getHour());
		System.out.println(timetoday.getMinute());
		System.out.println(timetoday.getSecond());
		System.out.println(timetoday.getNano());
		
		
		LocalDate bdy = LocalDate.of(2005, 01, 17);
		LocalDate ty = LocalDate.now();
		
		Period p = Period.between(bdy, ty);
		System.out.println(p.getYears()+" " + p.getMonths()+" " + p.getDays());
		
		
		ZonedDateTime usa = ZonedDateTime.now(ZoneId.of("America/New_York"));
		System.out.println(usa);
		
		ZonedDateTime india = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
		System.out.println(india);
			
		
		
		
		
	}

}
