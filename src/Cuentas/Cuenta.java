/**
 * Clase que representa una cuenta bancaria básica, permitiendo realizar
 * operaciones de ingreso y retirada de dinero.
 *
 * @author Iliyan
 * @version 1.0
 * @since 2025
 */

package Cuentas;

public class Cuenta {

    /**
     * Nombre del titular de la cuenta.
     */
    private String nombre;

    /**
     * Número identificador de la cuenta.
     */
    private String cuenta;

    /**
     * Saldo actual disponible.
     */
    private double saldo;

    /**
     * Constructor por defecto de la clase Cuenta.
     */
    public Cuenta() {
    }

    /**
     * Constructor de la clase Cuenta.
     *
     * @param nombre Nombre del titular.
     * @param cuenta Número de cuenta.
     * @param saldo  Saldo inicial disponible.
     */
    public Cuenta(String nombre, String cuenta, double saldo) {
        this.nombre = nombre;
        this.cuenta = cuenta;
        this.saldo = saldo;
    }

    /**
     * Obtiene el nombre del titular.
     *
     * @return Nombre del titular de la cuenta.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Modifica el nombre del titular.
     *
     * @param nombre Nuevo nombre del titular.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el número de cuenta.
     *
     * @return Número de cuenta.
     */
    public String getCuenta() {
        return cuenta;
    }

    /**
     * Modifica el número de cuenta.
     *
     * @param cuenta Nuevo número de cuenta.
     */
    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    /**
     * Obtiene el saldo actual disponible.
     *
     * @return Saldo actual de la cuenta.
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * Modifica el saldo disponible.
     *
     * @param saldo Nuevo saldo disponible.
     */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /**
     * Ingresa una cantidad positiva en la cuenta.
     *
     * @param cantidad Cantidad a ingresar.
     * @throws Exception Si la cantidad es negativa.
     */
    public void ingresar(double cantidad) throws Exception {
        if (cantidad < 0)
            throw new Exception("No se puede ingresar una cantidad negativa");
        saldo = saldo + cantidad;
    }

    /**
     * Retira dinero de la cuenta si hay saldo suficiente.
     *
     * @param cantidad Cantidad a retirar.
     * @throws Exception Si la cantidad es negativa o si no hay suficiente saldo.
     */
    public void retirar(double cantidad) throws Exception {

        if (cantidad <= 0)
            throw new Exception("No se puede retirar una cantidad negativa");

        if (saldo < cantidad)
            throw new Exception("No hay suficiente saldo");

        saldo = saldo - cantidad;
    }

    /**
     * Devuelve una representación en texto del titular y su número de cuenta.
     *
     * @return Cadena con el nombre del titular y el número de cuenta.
     */
    //comentario para el segundo commit
    @Override
    public String toString() {
        return "Titular: " + nombre + "\nCuenta: " + cuenta;
    }
}
