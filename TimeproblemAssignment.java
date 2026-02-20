package module1programs;

import java.util.Date;

public class TimeproblemAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Date d1=new Date();
        System.out.println(d1.getTime());
        
        Date d2=new Date(d1.getTime()-(1000*60*60*24*30l));
        Date d3=new Date((1000*60*60*24*30l));
        System.out.println(d2);
        System.out.println(d3);
        String format1=                d2.toString();
        
        String day=        format1.substring(8, 10);
        System.out.println(day);
   
        String month=        format1.substring(4, 7);
        System.out.println(month);
        
        String year=        format1.substring(format1.length()-4);
        System.out.println(year);
        String hour= format1.substring(11,19);
        System.out.println(hour);
        String min= format1.substring(14,16);
        System.out.println(min);
        String sec= format1.substring(17,19);
        System.out.println(sec);
       
       
	System.out.print(day.concat("-").concat(month).concat("-").concat(year).concat("-").concat(hour).concat("-").concat(min).concat("-").concat(sec));
	
	}

}
