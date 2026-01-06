package unit1.inheritance;

public class Test {
	
	public static void main(String[] args) {
		
		Programmer pg = new Programmer();
		
		pg.id = 343;
		pg.name = "Suman KC";
		pg.company = "Google";
		pg.salary = 500000;
		pg.progLang = "Java";
		pg.project = "G-Map";
		pg.bonus = 80000;
		
		pg.print();
	}

}
