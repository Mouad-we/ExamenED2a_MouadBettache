package examen;
/**
 * Clase que almacena el atributo privado fechaValida y el método validarFecha
 * @author Mouad
 * @version 1.0
 */
public class Fecha {
	private static boolean fechaValida;
	/**
	 * Método booleano que valida fechas y que le entra como parametro el anio, el mes y el dia. Devuelve un boolean si la fecha es correcta. El atributo de clase fechaValida, se inicia en el método.
	 * 
	 * @param anio
	 * @param mes
	 * @param dia
	 * @return fechaValida 
	 *
	 */
	public static boolean validarFecha(int anio, int mes, int dia) {
		fechaValida = false;
		if ((dia > 0) && (mes > 0) && (anio > 0)) {
			if ((mes <= 12) && (dia <= 31)) {
				if (mes == 2) {
					fechaValida = dia <= 28;
				} else if (mes % 2 == 0) {
					fechaValida = dia <= 30;
				} else {
					fechaValida = dia <= 31;
				}
			}
		}
		return fechaValida;
	}
}