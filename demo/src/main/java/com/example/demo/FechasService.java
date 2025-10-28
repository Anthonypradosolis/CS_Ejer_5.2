package com.example.demo;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Year;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.springframework.stereotype.Service;

@Service
public class FechasService {

	/**
	 * Devuelve el número de días entre dos fechas (valor absoluto).
	 * Cuenta días completos entre las fechas. Ej: entre 2025-01-01 y 2025-01-02 => 1.
	 */
	public long diasEntre(LocalDate date1, LocalDate date2) {
		if (date1 == null || date2 == null) {
			throw new IllegalArgumentException("Las fechas no pueden ser null");
		}
		return Math.abs(ChronoUnit.DAYS.between(date1, date2));
	}

	/**
	 * Devuelve la lista de años bisiestos comprendidos entre las dos fechas (ambas incluidas).
	 * Retorna una lista de enteros con los años que son bisiestos en el rango de años
	 * definido por las fechas (se consideran sólo los años, sin tener en cuenta días/meses).
	 */
	public List<Integer> aniosBisiestosEntre(LocalDate date1, LocalDate date2) {
		if (date1 == null || date2 == null) {
			throw new IllegalArgumentException("Las fechas no pueden ser null");
		}
		int start = Math.min(date1.getYear(), date2.getYear());
		int end = Math.max(date1.getYear(), date2.getYear());
		return IntStream.rangeClosed(start, end)
				.filter(Year::isLeap)
				.boxed()
				.collect(Collectors.toList());
	}

	/**
	 * Cuenta en cuántos años, entre las dos fechas (ambas incluidas), el 1 de enero fue domingo.
	 * Se evalúa para cada año del rango [minYear, maxYear] si el 1 de enero de ese año
	 * tiene DayOfWeek.SUNDAY.
	 */
	public long cuentaEnero1DomingoEntre(LocalDate date1, LocalDate date2) {
		if (date1 == null || date2 == null) {
			throw new IllegalArgumentException("Las fechas no pueden ser null");
		}
		int start = Math.min(date1.getYear(), date2.getYear());
		int end = Math.max(date1.getYear(), date2.getYear());
		return IntStream.rangeClosed(start, end)
				.mapToObj(y -> LocalDate.of(y, 1, 1))
				.filter(d -> d.getDayOfWeek() == DayOfWeek.SUNDAY)
				.count();
	}

	/**
	 * Selecciona la operación según el nombre del botón y devuelve una representación
	 * textual del resultado. Las fechas pueden ser null — en ese caso lanza IllegalArgumentException.
	 */
	public String seleccionarBoton(String tipoboton, LocalDate date1, LocalDate date2){
		if (tipoboton == null) {
			throw new IllegalArgumentException("El tipo de boton no puede ser null");
		}
		switch (tipoboton) {
			case "CONTAR":
				long dias = diasEntre(date1, date2);
				return String.format("Días entre %s y %s: %d", date1, date2, dias);
			case "BISIESTOS":
				List<Integer> bis = aniosBisiestosEntre(date1, date2);
				return bis.isEmpty() ? "No hay años bisiestos en el rango" : "Años bisiestos: " + bis.toString();
			case "ENERO":
				long cuenta = cuentaEnero1DomingoEntre(date1, date2);
				return String.format("Número de años cuyo 1 de enero fue domingo entre %d y %d: %d", 
						Math.min(date1.getYear(), date2.getYear()), Math.max(date1.getYear(), date2.getYear()), cuenta);
			default:
				return "Operación no reconocida: " + tipoboton;
		}
	}

}
