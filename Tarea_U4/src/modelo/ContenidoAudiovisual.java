package modelo;

public abstract class ContenidoAudiovisual {
	private static int contar = 0;
	private int id;
	private String titulo;
	private int duracionEnMinutos;
	private String genero;

	// Constructor
	public ContenidoAudiovisual(String titulo, int duracionEnMinutos, String genero) {
		this.id = ++contar;
		this.titulo = titulo;
		this.duracionEnMinutos = duracionEnMinutos;
		this.genero = genero;
	}

	// Getters y Setters
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getDuracionEnMinutos() {
		return duracionEnMinutos;
	}

	public void setDuracionEnMinutos(int duracionEnMinutos) {
		this.duracionEnMinutos = duracionEnMinutos;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public int getId() {
		return id;
	}

	@Override
	public String toString() {
		return String.format("[%d] %s (%d min) - Género: %s", getId(), getTitulo(), getDuracionEnMinutos(),
				getGenero());
	}
}