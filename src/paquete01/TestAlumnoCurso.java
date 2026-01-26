package paquete01;

public class TestAlumnoCurso {

	public static void main(String[] args) {
		Curso C1, C2;
		Alumno al1, al2;
		
		C1 = new Curso(142, "DAM3", true);
		C2 = new Curso(142, "DAM3", true);
		
		al1 = new Alumno(243, "20979396S", 0, true, C1);
		Alumno al3 = new Alumno(334, "20979797S", 0, false, new Curso(677, "MP3", false));
		
		
		
		if(C1 == C2) System.out.println("C1 Y C2 SON IGUALES");
		
		Curso C3 = new Curso(156, "ASI3");
		
		System.out.println("El curso " + C3.getCodCurso() +" se llama: " + C3.getDescripcion()+".");
		
		C3.setDescripcion(null);
	}

}
