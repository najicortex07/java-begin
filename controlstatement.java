package javarevision;
import java.util.Scanner;

public class controlstatement {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		
		System.out.println("if student present enter a value =(p or P) or onduty (o or O)  or absent (a or A)"
				);
		System.out.println("Enter a valid Ans:");
		char attendance =sc.next().charAt(0);
		
		if(attendance=='a' || attendance=='A') {
			System.out.println("Absent");
		}
		else if (attendance=='p' || attendance=='P') {
			System.out.println("Present");
		}
		else if (attendance=='o' || attendance=='O') {
			System.out.println("On-Duty");
		}
		else {
			System.out.println("invalid input");
		}
		
		//Switch case
		
		switch(attendance)
		{
		case 'p':
			System.out.println("present");
			break;
		case 'o':
			System.out.println("on-duty");
			break;
		case 'a':
			System.out.println("Absent");
			break;
		default:
			System.out.println("invalid");
		}
		

	}

}
