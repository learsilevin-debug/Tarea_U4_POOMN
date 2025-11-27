package modelo;

public class Comercial extends ContenidoAudiovisual {
	private String marcaCliente;
	private String publicoObjetivo;

	public Comercial(String titulo, int duracionEnMinutos, String genero, String marcaCliente, String publicoObjetivo) {
		super(titulo, duracionEnMinutos, genero);
		this.marcaCliente = marcaCliente;
		this.publicoObjetivo = publicoObjetivo;
	}

	// Getters y Setters: marcaCliente
	public String getMarcaCliente() {
		return marcaCliente;
	}

	public void setMarcaCliente(String marcaCliente) {
		this.marcaCliente = marcaCliente;
	}

	// Getters y Setters: publicoObjetivo
	public String getPublicoObjetivo() {
		return publicoObjetivo;
	}

	public void setPublicoObjetivo(String publicoObjetivo) {
		this.publicoObjetivo = publicoObjetivo;
	}

	public void imprimirEstrategia() {
		System.out.println("El comercial es para la marca " + marcaCliente + " y apunta a: " + publicoObjetivo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(super.toString());
		sb.append("\n  Tipo: Comercial");
		sb.append("\n  Marca: ").append(getMarcaCliente());
		sb.append("\n  Público: ").append(getPublicoObjetivo());
		sb.append("\n");
		return sb.toString();
	}

}