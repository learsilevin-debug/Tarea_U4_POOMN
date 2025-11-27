package modelo;

import java.util.List;

public class SerieDeTV extends ContenidoAudiovisual {
	private int numTemporadas;
	private List<Temporada> temporadas;

	public SerieDeTV(String titulo, int duracionEnMinutos, String genero, int numTemporadas,
			List<Temporada> temporadas) {
		super(titulo, duracionEnMinutos, genero);
		this.numTemporadas = numTemporadas;
		this.temporadas = temporadas;
	}

	// Getters y Setters: numero de Temporadas
	public int getNumTemporadas() {
		return numTemporadas;
	}

	public void setNumTemporadas(int numTemporadas) {
		this.numTemporadas = numTemporadas;
	}

	// Getters y Setters: temporadas
	public List<Temporada> getTemporadas() {
		return temporadas;
	}

	public void setTemporadas(List<Temporada> temporadas) {
		this.temporadas = temporadas;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(super.toString());
		sb.append("\n Tipo: Serie de TV");
		sb.append("\n Temporadas: ").append(getNumTemporadas());
		sb.append("\n Detalle: ");

		if (getTemporadas() != null && !getTemporadas().isEmpty()) {
			for (Temporada t : getTemporadas()) {
				sb.append("\n   + ").append(t.toString());
			}
		} 
		sb.append("\n");
		return sb.toString();
	}
}