package CamilaCastro;

public class Biblioteca {

	public Biblioteca() {

	}

	String Titulo;
	String Autor;
	int ISBN;
	int Ejemplares;
	boolean Prestamo;

	public Biblioteca(String titulo, String autor, int iSBN, int ejemplares) {
		super();
		this.Titulo = titulo;
		this.Autor = autor;
		this.ISBN = iSBN;
		this.Ejemplares = ejemplares;
	}

	public String getTitulo() {
		return Titulo;
	}

	public void setTitulo(String titulo) {
		Titulo = titulo;
	}

	public String getAutor() {
		return Autor;
	}

	public void setAutor(String autor) {
		Autor = autor;
	}

	public int getISBN() {
		return ISBN;
	}

	public void setISBN(int iSBN) {
		ISBN = iSBN;
	}

	public int getEjemplares() {
		return Ejemplares;
	}

	public void setEjemplares(int ejemplares) {
		Ejemplares = ejemplares;
	}

	public String toString() {
		return "Biblioteca [Titulo=" + Titulo + ", Autor=" + Autor + ", ISBN=" + ISBN + ", Ejemplares=" + Ejemplares
				+ "]";
		}

	public void MostrarDatos() {
		System.out.println(toString());
	}

	public boolean Prestamo() {
		if (this.Ejemplares < 0) {
			this.Ejemplares--;
			System.out.println("Prestamo exitoso");
			return true;

		} else {
			System.out.println("No hay stock.");
			return false;
		}

	}

	public void devolucion() {
		System.out.println("Tu has echo una devolucion.");
		Ejemplares += 1;
	}

}
