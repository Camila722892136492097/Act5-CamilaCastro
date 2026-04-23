package CamilaCastro;

public class Main {

	public static void main(String[] args) {
	

				Biblioteca biblioteca1 = new Biblioteca("It", "Stephen King", 222, 2);
				
				biblioteca1.setTitulo("It");
		        biblioteca1.setAutor("Stephen King");
		        biblioteca1.setISBN(222);
		        biblioteca1.setEjemplares(2);
				// biblioteca biblioteca2 = new biblioteca("It", "Stephen King", 222, 2);
				// biblioteca biblioteca3 = new biblioteca("Dune", "Frank Herbert", 333, 4);
				// biblioteca biblioteca4 = new biblioteca("El Hobbit", "Tolkien", 444, 1);
				// biblioteca biblioteca5 = new biblioteca("Dracula", "Bram Stoker", 555, 5);

				Biblioteca copia1 = new Biblioteca();

				copia1.Prestamo();
				copia1.devolucion();

				biblioteca1.MostrarDatos();

	}
	
}
