/**
 * Clase principal para probar clientes, cuentas y operaciones bancarias.
 * @author José Reina Llera
 */
public class testbanco
/**
 * Método principal que ejecuta la simulación de operaciones entre cuentas.
 * @param args Argumentos de ejecución.
 */

{public static void main(String[] args) {
	/* Antonio y Beatriz se hacen clientes del banco */
	cliente antonio = new cliente("123456789Z", "Antonio Alonso", "Av. Pueblo Saharaui, s/n");
	cliente beatriz = new cliente("987654321A", "Beatriz Benítez", "Calle Sol, 4");

	/* Por defecto, todas las cuentas nuevas tienen 100€ */
	cuenta cuentaAntonio = new cuenta(48151, 100, antonio);
	cuenta cuentaBeatriz = new cuenta(62342, 100, beatriz);

	/* Antonio y Beatriz consultan el saldo */
	mostrarSaldo(cuentaAntonio, cuentaBeatriz);

	/* Beatriz transfiere 50€ a Antonio */
	cuentaBeatriz.setSaldo(cuentaBeatriz.getSaldo() - 50);
	cuentaAntonio.setSaldo(cuentaAntonio.getSaldo() + 50);
	/**
     * Muestra por consola el saldo actual de las cuentas de Antonio y Beatriz.
     * @param cuentaAntonio Cuenta bancaria de Antonio.
     * @param cuentaBeatriz Cuenta bancaria de Beatriz.
     */

	mostrarSaldo(cuentaAntonio, cuentaBeatriz);

	/* Antonio gana 100€ en una rifa y lo ingresa en su cuenta */
	cuentaAntonio.setSaldo(cuentaAntonio.getSaldo() + 100);

	/* Beatriz tiene que pagar 30€ a hacienda y retira el dinero */
	cuentaBeatriz.setSaldo(cuentaBeatriz.getSaldo() - 30);

	mostrarSaldo(cuentaAntonio, cuentaBeatriz);

	/* Antonio transfiere 50€ a Beatriz y vuelven a consultar el saldo de su cuenta */
	cuentaAntonio.setSaldo(cuentaAntonio.getSaldo() - 50);
	cuentaBeatriz.setSaldo(cuentaBeatriz.getSaldo() + 50);

	mostrarSaldo(cuentaAntonio, cuentaBeatriz);

}

private static void mostrarSaldo(cuenta cuentaAntonio, cuenta cuentaBeatriz)
{
	System.out.println("La cuenta de " + cuentaAntonio.getTitular().getNombre() + " tiene " + cuentaAntonio.getSaldo() + " euros.");
	System.out.println("La cuenta de " + cuentaBeatriz.getTitular().getNombre() + " tiene " + cuentaBeatriz.getSaldo() + " euros.");
}
}
