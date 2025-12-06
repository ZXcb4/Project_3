package KKU_Project3;

public class GradStudent extends Student {
	public GradStudent(String name,String id,int courses) {
		this.name = name;
		this.id = id;
		this.courses = courses;
		p_min = 80;
		h_mark = 0;
		type = "Grad student";
	}
}

