package KKU_Project3;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;


public class Data {
	public void save(Student s , boolean t) {
		
		try {
            FileWriter data = new FileWriter("C:\\Users\\zida7\\eclipse-workspace\\KKU_Project 3\\src\\KKU_Project3\\Data.txt", t); 
            if(s.mark != null)
            	data.write(SaveStudent(s.name , s.id , s.courses , s.type , s.mark));
            else
            	data.write(SaveStudent(s.name , s.id , s.courses , s.type));
           
            data.close(); 
        } catch (IOException E) {
            System.out.println("Error");
        }
	}
	public ArrayList<Student> load() {

	    ArrayList<Student> Students = new ArrayList<>();

	    try {
	        File data = new File("C:\\Users\\zida7\\eclipse-workspace\\KKU_Project 3\\src\\KKU_Project3\\Data.txt");
	        Scanner input = new Scanner(data);

	        Student s = null;
	        ArrayList<Float> marks = null;

	        while (input.hasNextLine()) {
	            String line = input.nextLine().trim();

	            if (line.startsWith("@")) { 
	                if (s != null) Students.add(s);

	                s = new Student();
	                s.name = line.substring(1, line.length() - 1);
	                marks = new ArrayList<>();
	            }
	            else if (s != null) {
	                if (line.endsWith(";")) 
	                    line = line.substring(0, line.length() - 1);

	                if (s.id == null) {
	                    s.id = line;
	                } 
	                else if (s.courses == 0) {
	                    s.courses = Integer.parseInt(line);
	                } 
	                else if (s.type == null) {
	                    s.type = line;
	                } 
	                else {
	                    if (!line.equals("")) 
	                        marks.add(Float.parseFloat(line));
	                }
	            }
	        }

	        if (s != null) {
	            s.mark = marks;
	            Students.add(s);
	        }

	        input.close();

	    } catch (Exception E) {
	        System.out.println("Error loading data");
	    }

	    return Students;
	}

	public String SaveStudent(String name , String id , int courses , String type , ArrayList<Float> mark ) {
		String s = "@" + name + ";\n" + id + ";\n" + courses + ";\n" + type + ";\n";
		for(float m : mark) {
			s += m +";\n";
		}
		return s;
	}
	public String SaveStudent(String name , String id , int courses , String type) {
		String s = "@" + name + ";\n" + id + ";\n" + courses + ";\n" + type + ";;\n";
		
		return s;
	}
}
