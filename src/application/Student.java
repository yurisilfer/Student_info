package application;

public class Student {
	
	private String name;
	private String grade;
	private int age;
	
	private double note1;
	private double note2;
	private double note3;
	
	public Student(String name, String grade, int age, double note1, double note2, double note3) {
		this.name = name;
		this.grade = grade;
		this.age = age;
		this.note1 = note1;
		this.note2 = note2;
		this.note3 = note3;
	}
	
	public double calcAverage() {
		return (note1 + note2 + note3) / 3;
	}
	
	public boolean isApproved() {
		return calcAverage() >= 7.0;
	}
	
	public void showReport() {
		 System.out.println("\n===== BOLETIM =====");
		 System.out.println();
		 
		 System.out.println("Name: " + name);
		 System.out.println("Grade: " + grade);
		 System.out.println("Age: " + age);
		 
		 System.out.println();
		 
		 System.out.println("Note 1: " + note1); 
		 System.out.println("Note 2: "+ note2);
		 System.out.println("Note 3: " + note3);
		 
		 System.out.println();
		 
		 System.out.printf("Média: %.2f%n", calcAverage());
		 
		 if(isApproved()) {
			 System.out.println("Status: APROVADO");
		 }else {
			 System.out.println("Status: REPROVADO");
		 }
	}
	
	
}
