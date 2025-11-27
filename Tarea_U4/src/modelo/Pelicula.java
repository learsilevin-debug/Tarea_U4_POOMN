package modelo;

import java.util.List;

public class Pelicula extends ContenidoAudiovisual {
	private String estudio;
	private List<Actor> elenco;

	public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio, List<Actor> elenco) {
		super(titulo, duracionEnMinutos, genero);
		this.estudio = estudio;
		this.elenco = elenco;
	}

	// Getters y Setters
	public String getEstudio() {
		return estudio;
	}

	public void setEstudio(String estudio) {
		this.estudio = estudio;
	}

	public List<Actor> getElenco() {
		return elenco;
	}

	public void setElenco(List<Actor> elenco) {
		this.elenco = elenco;
	}

	// Metodo para que se vean los detalles.
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();

		// 1. Agrega la linea base 
		sb.append(super.toString());

		// 2. Agrega los detalles especificos de Pelicula
		sb.append("\n Tipo: Pelicula");
		sb.append("\n Estudio: ").append(estudio);
		sb.append("\n Elenco: ");

		if (elenco != null && !elenco.isEmpty()) {
			for (Actor actor : elenco) {
				sb.append(actor.getNombre()).append(" (").append(actor.getEdad()).append(") ");
			}
		}
		sb.append("\n");
		return sb.toString();
	}
}