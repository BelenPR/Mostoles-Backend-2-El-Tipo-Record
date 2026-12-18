import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.Estudiante;
import com.example.Facultad;
import com.example.Genero;

void main() {
	
	/*Ejemplo del tipo BigDecimal, especialmente creado para almacenar currency (moneda)*/
	BigDecimal salario;
	salario = new BigDecimal(3500.45);
	// Imprime el salario con sintaxis de java 25 
	IO.println(salario);
	
	/* Creación de 3 estudiantes: 2 hombres y 1 mujer */
	Estudiante juan = new Estudiante(
			"Juan", "García", "López", Genero.HOMBRE, 6,
			LocalDate.of(2024, 9, 10), LocalDate.of(2002, 3, 15),
			Facultad.INFORMATICA, new BigDecimal("1200.50"));

	Estudiante carlos = new Estudiante(
			"Carlos", "Martínez", "Ruiz", Genero.HOMBRE, 5,
			LocalDate.of(2023, 9, 12), LocalDate.of(2001, 7, 22),
			Facultad.INGENIERIA, new BigDecimal("800.00"));

	Estudiante maria = new Estudiante(
			"María", "Fernández", "Sánchez", Genero.MUJER, 7,
			LocalDate.of(2024, 9, 9), LocalDate.of(2003, 1, 30),
			Facultad.CIENCIAS, new BigDecimal("1500.75"));

	IO.println(juan);
	IO.println(carlos);
	IO.println(maria);
	
}