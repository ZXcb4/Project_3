package KKU_Project3;

public class UndergradStudent extends Student {
	public UndergradStudent(String name,String id,int courses) {
		this.name = name;
		this.id = id;
		this.courses = courses;
		p_min = 60;
		h_mark = 0;
		type = "Undergrad student";
	}
}