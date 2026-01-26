package paquete01;

public class Alumno {
	private int codAlumno;
	private String dni;
	private double cuota;
	private boolean becado;
	private Curso curso;
	
	/**
	 * @param codAlumno
	 * @param dni
	 * @param cuota
	 * @param becado
	 * @param curso
	 */
	
	if(becado) this.cuota = 50;
	else this.cuota = 100;
	
	public Alumno(int codAlumno, String dni, double cuota, boolean becado, Curso curso) {
		this.codAlumno = codAlumno;
		this.dni = dni;
		this.cuota = cuota;
		this.becado = becado;
		this.curso = curso;
	}
	
	
	public int getCodAlumno() {
		return codAlumno;
	}
	public void setCodAlumno(int codAlumno) {
		this.codAlumno = codAlumno;
	}
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	public double getCuota() {
		return cuota;
	}
	public void setCuota(double cuota) {
		this.cuota = cuota;
	}
	public boolean isBecado() {
		return becado;
	}
	public void setBecado(boolean becado) {
		this.becado = becado;
	}
	public Curso getCurso() {
		return curso;
	}
	public void setCurso(Curso curso) {
		this.curso = curso;
	}




}
