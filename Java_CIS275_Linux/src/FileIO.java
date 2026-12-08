import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import javax.swing.JFileChooser;

public class FileIO {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student[] students = new Student[10];
		
		String fName,middleI,lName;
		int score; 
		PrintWriter pw = null; 
		Scanner scr = null;
		File file = null;
		File opFile = null;
		int selection; 
		JFileChooser chooser = new JFileChooser(); 
		//select a file to import 
		if (selection == chooser.APPROVE_OPTION) {
			file = chooser.getSelectedFile();
			
		}
		else {
			System.exit(0);
		}
		
		//read the file and populate the student array
		try {	
			scr = new Scanner(file);
			int i = 0;
			while (scr.hasNext()) {
				fName = scr.next().trim();
				middleI = scr.next().trim();
				lName = scr.nextInt().trim();
				students[i] = new Student(fName, middleI, lName, score);
				i = i + 1;
			}
			scr.close(); 
		}
		opFile = new File("output.tx"); 
		pw = newPrintWriter(opFile);
		for (i = 0; i < Students.getNumStudents(); i++) { 
			pw.print(students[i].getFullName(): 
			pw.print(students[i].getScore()));
			pw.println(students[i].getGrade())
		}
		catch (FileNotFoundException) {
			System.exit(0);
		}
		
		
		//traverse the array and output details to an output file. 
	}

}
