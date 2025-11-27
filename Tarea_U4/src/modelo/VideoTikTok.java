package modelo;

public class VideoTikTok extends ContenidoAudiovisual {
	private String creador;

	// Constructor
	public VideoTikTok(String titulo, int duracionEnMinutos, String genero, String creador) {
		super(titulo, duracionEnMinutos, genero);
		this.creador = creador;
	}

	// Getters y Setters: creador
	public String getCreador() {
		return creador;
	}

	public void setCreador(String creador) {
		this.creador = creador;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(super.toString());
		sb.append("\n Tipo: Video TikTok");
		sb.append("\n Reto: ").append(getCreador());
		sb.append("\n");
		return sb.toString();
	}
}