
public class Student {
	
	private String fName;
	private String middle;
	private String lName;
	private int score;
	
	private String fullName;
	private char grade;
	private static int numStudents = 0;
	
	public Student(String fName, String middleI, String Lname, int score) {
		this.fName = fName;
		this.middleI = middleI;
		this.lName = lName;
		this.fullName = fName + "" + middleI + "" lName;
		this.grade = calcGrade(this.score);
		numStudents++; 
	}
	
	private char calcGrade(int score) {
		char grade; 
		if (score >= 90) {
			grade = 'A';
		}
		else if (score >= 80) {
			grade = 'B';

		}
		else if (score >= 70) {
			grade = 'C';
		}
		else if (score >= 60) {
			grade = 'D';
		}
		else {
			grade = 'F';
		}
		return grade;
	}
	
	public string getfullName() {
		return this.fullName;
	}
	public int getScore() {
		return this.score;
	}
	public char getGrade() {
		return this.grade;
	}
	public static int getNumStudents() {
		return numStudents;
	}
 
}
