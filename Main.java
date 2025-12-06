package KKU_Project3;

import java.util.*;

public class Main {

	public static void main(String[] args) {
		RegistrationSystem r = new RegistrationSystem();
		Scanner input = new Scanner (System.in);
		r.load();
		for(int i=0 ; i != 1;) {
			System.out.print("Menu: \r\n"
					+ "1. Enter Student Details \r\n"
					+ "2. Enter Marks \r\n"
					+ "3. Display all students. \r\n"
					+ "4. Display Student Details \r\n"
					+ "5. Exit \r\n"
					+ "Enter your choice: ");
			int choice = input.nextInt();
			System.out.println("");
			input.nextLine();
			if (choice == 1){
				r.EnterStudent();
				r.Save();
			}
			else if(choice == 2) {
				r.StudentMark();
				r.Save();
			}
			else if(choice == 3) {
				r.AllStudents();
			}
			else if (choice == 4) {
				r.StudentDetails();
			}
			else if(choice == 5)
				i++;	
			else
				System.out.println("Please choose between 1 and 5\n\n");
		}
		input.close();
	}
	

}
