package application;

import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite o nome do aluno: ");
		String name = sc.nextLine();
		System.out.print("Digite a série: ");
		String grade = sc.nextLine();
		System.out.print("Digite a idade: ");
		int age = sc.nextInt();
		
		System.out.print("Digite a primeira nota: ");
		double note1 = sc.nextDouble();
		System.out.print("Digite a segunda nota: ");
		double note2 = sc.nextDouble();
		System.out.print("Digite a terceira nota: ");
		double note3 = sc.nextDouble();
		
		Student student = new Student(name, grade, age, note1, note2, note3);
				
		student.showReport();		
		
		
		sc.close();

	}

}
