package modelo;

import java.util.List;

public class Documental extends ContenidoAudiovisual {
	private String tema;
	private List<Investigador> investigadores;

	public Documental(String titulo, int duracionEnMinutos, String genero, String tema,
			List<Investigador> investigadores) {
		super(titulo, duracionEnMinutos, genero);
		this.tema = tema;
		this.investigadores = investigadores;
	}

	// Getters y Setters: tema
	public String getTema() {
		return tema;
	}

	public void setTema(String tema) {
		this.tema = tema;
	}

	// Getters y Setters: investigadores
	public List<Investigador> getInvestigadores() {
		return investigadores;
	}

	public void setInvestigadores(List<Investigador> investigadores) {
		this.investigadores = investigadores;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(super.toString());
		sb.append("\n Tipo: Documental");
		sb.append("\n Tema: ").append(getTema());
		sb.append("\n Investigadores: ");

		if (getInvestigadores() != null && !getInvestigadores().isEmpty()) {
			for (Investigador inv : getInvestigadores()) {
				sb.append("\n   + ").append(inv.toString());
			}
		} 
		sb.append("\n");
		return sb.toString();
	}

}