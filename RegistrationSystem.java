package KKU_Project3;
import java.util.*;


public class RegistrationSystem {
	Scanner input = new Scanner (System.in);
	HashMap<String,Student> Students = new HashMap<>();
	Data D = new Data();
	String name;
	String id;
	int courses;

	public void EnterStudent() {
		System.out.println("Enter Student Name: ");
		String name_e = input.nextLine().trim();
		name = null;
		name =name_e.substring(0,1).toUpperCase();
		for (int j = 1; j < name_e.length();j++) {
			if (name_e.charAt(j-1) == ' ' ) {
				name = name + name_e.substring(j,j+1).toUpperCase();
			}
			else {
				name = name + name_e.substring(j,j+1);
			}
		}
		for (int j = 0; j !=1;) {
			j=1;
			System.out.println("Enter ID Number: ");
			id = input.nextLine();
			if (id.charAt(0) != '4') {
				System.out.println("id must start with 4.\n");
				j--;
			}
			if (id.length() != 9) {
				System.out.println("The id must consist of 9 digits.\n");
				j--;
			}
		}
		for(int j = 0; j != 1;) {
			System.out.println("How many courses last semester?");
			courses = input.nextInt();
			input.nextLine();
			if (courses > 5 || courses < 1)
				System.out.println("The number of courses is incorrect; it must be between 1 and 5.\n");
			else
				j = 1;
		}
		System.out.println("Enter 1 for grad student or enter 2 for undergradstudent");
		for(int j=0; j==0;) {
			int UOG = input.nextInt();
			input.nextLine();
			if(UOG== 1) {
				AddGStudent();
				j = 1;
			}
			else if(UOG== 2) {
				AddUStudent();
				j = 1;
			}
			else {
				System.out.println("Please choose between 1 or 2");
			}
		}
	}
	public void AddUStudent(){
		Students.put(id , new UndergradStudent(name,id,courses));
	}
	public void AddGStudent(){
		Students.put(id , new GradStudent(name,id,courses));
	}
	public void AllStudents() {
		System.out.println("==============================================\n");
		for(String id : Students.keySet()) {
			Student s = Students.get(id);
			System.out.println("Student name: " + s.name + "\nStudent ID: " + s.id);
			System.out.println("\n==============================================\n");
		}
	}
	public void StudentMark() {
		System.out.println("Please enter student ID");
		id = input.nextLine();
		if (!Students.containsKey(id)) {
			System.out.println("There is no student with this ID.\n");
			 return;
		}
		Student s = Students.get(id);
		for (int j=0;j<s.courses;) {
			System.out.print("Enter mark " + (j+1) + ": ");
			float mark_e = input.nextFloat();
			input.nextLine();
			if (mark_e>=0 && mark_e<=100 && s.h_mark == 0) {
				s.mark.add(j,mark_e);
				j++;
			}
			else if(mark_e>=0 && mark_e<=100){
				s.mark.set(j,mark_e);
				j++;
			}
			else {
				System.out.println("The mark must be between 100 and 0.");
			}
		}
		for(float m : s.mark) {
			s.avg = s.avg + m;
		}
		s.avg = s.avg / s.courses;
		s.h_mark = 1;
		Students.put(id,s);
	}
	public void StudentDetails() {
		String m_m;
		String p_f;
		System.out.println("Please enter student ID");
		id = input.nextLine();
		if (!Students.containsKey(id)) {
			System.out.println("There is no student with this ID.\n");
			 return;
		}
		Student s = Students.get(id);
		System.out.println("Name: " + s.name);
		System.out.println("KKU id: " + s.id);
		System.out.println("Student type: " + s.type);
		System.out.print("Course   Mark   "
				+ "  P/F      "
				+ "Avg: " + s.avg + " \r\n"
				+ "==================================== \r\n");
		int j = 1;
		for(float m : s.mark) {
			if(m ==  Collections.max(s.mark)){
				m_m = "Max";
			}
			else if (m ==  Collections.min(s.mark)){
				m_m = "Min";
			}
			else {
				m_m = "--";
			}
			if(m >= s.p_min) {
				p_f = "Pass";
			}
			else {
				p_f = "Fail";
			}
			System.out.println(j + "         " + m + "      " + p_f + "        " + m_m);
			j++;
		}
		System.out.println("\n");
	}
	public void Save() {
		int i = 0;
	for (Student s : Students.values()) {
		if (i == 0) {
			D.save(s,false);
			i++;
		}
		else
			D.save(s,true);
		
    	}
	
	}
	public void load(){
		ArrayList<Student> sList = D.load();
		for (Student s : sList ) {
			Students.put(s.id, s);
		}
	}
}
