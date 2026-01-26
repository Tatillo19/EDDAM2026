package paquete01;

import java.util.Objects;

public class Curso {
	private int codCurso;
	private String descripcion;
	private boolean subvencionado;

	/**
	 * @param codCurso
	 * @param descripcion
	 * @param subvencionado
	 */
	public Curso(int codCurso, String descripcion, boolean subvencionado) {
		this.codCurso = codCurso;
		this.descripcion = descripcion;
		this.subvencionado = subvencionado;
	}
	
	/**
	 * Constructor sin subvención
	 * @param codCurso
	 * @param descripcion
	 */
	public Curso(int codCurso, String descripcion) {
		this.codCurso = codCurso;
		this.descripcion = descripcion;
		this.subvencionado = false;
	}

	
	
	
	//////////////GETTERS Y SETTERS /////////////////

	public int getCodCurso() {
		return codCurso;
	}

	public void setCodCurso(int codCurso) {
		this.codCurso = codCurso;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public boolean isSubvencionado() {
		return subvencionado;
	}

	public void setSubvencionado(boolean subvencionado) {
		this.subvencionado = subvencionado;
	}

	
	
	////////////ToString/////////////
	
	@Override
	public String toString() {
		/*
		 * return "Curso [codCurso=" + codCurso + ", descripcion=" + descripcion + ", subvencionado=" + subvencionado
				+ "]";
		 */

		String mensaje;
		mensaje = "El curso " + getCodCurso() + " se llama: " + getDescripcion() + " y "
	}


	
	//////////// EQUALS Y HASHCODE //////////
	
	@Override
	public int hashCode() {
		return Objects.hash(codCurso, descripcion, subvencionado);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Curso other = (Curso) obj;
		return codCurso == other.codCurso && Objects.equals(descripcion, other.descripcion)
				&& subvencionado == other.subvencionado;
	}

	
}