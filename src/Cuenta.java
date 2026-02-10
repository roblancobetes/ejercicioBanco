
import java.util.Objects;

public class Cuenta extends Object implements Comparable<Cuenta> {
    
    //Atributos de la clase
    private double saldo;

    private String iban;

    private String titular;

    //Método constructor
    public Cuenta(int saldo, String iban, String titular) {

        if (saldo < 0) throw new IllegalArgumentException("No se admiten transferencias de cantidades negativas");
        
        this.saldo = saldo;
        this.iban = iban;
        this.titular = titular;
    }

    //Métodos getters y setters
    public double getSaldo() {
        return this.saldo;
    }

    public void setSaldo(double saldo) {
        if (saldo < 0) throw new IllegalArgumentException("No se admiten transferencias de cantidades negativas");
        
        this.saldo = saldo;
    }

    public String getIban() {
        return this.iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }


    //Método para retirar una cantidad de la cuenta
    public void retirar(double cantidad) throws SaldoInsuficienteException {

        if (cantidad < 0) throw new IllegalArgumentException("No se admiten transferencias de cantidades negativas");
        
        if (this.saldo < cantidad) 
            throw new SaldoInsuficienteException("Saldo insuficiente para la operación");

        this.saldo -= cantidad;

    }

        //Método para ingresar una cantidad de la cuenta
    public void ingresar(double cantidad) throws SaldoInsuficienteException {

        if (cantidad < 0) throw new IllegalArgumentException("No se admiten transferencias de cantidades negativas");

        this.saldo += cantidad;

    }

    public void transferir(Cuenta other, double cantidad) throws SaldoInsuficienteException {

        if (cantidad < 0) throw new IllegalArgumentException("No se admiten transferencias de cantidades negativas");
        
        if (this.saldo < cantidad) 
            throw new SaldoInsuficienteException("Saldo insuficiente para la operación");

        this.saldo -= cantidad;
        other.saldo += cantidad;

    }

    //Método compareTo para poder ordenar una lista de cuentas
    @Override
    public int compareTo(Cuenta other) {
        if (this.saldo > other.saldo) return 1;
        else if (this.saldo < other.saldo) return -1;
        else return 0;
    }

    //Sobreescribir métodos de la clase object
    @Override
    public boolean equals(Object other) {

        //Comprobar si los objetos tienen la misma referencia o pertenecen a clases distintas
        if (this == other) return true;
        else if  (other == null || this.getClass() != other.getClass()) return false;

        //En caso contrario (misma clase distinta referencia) comparar los atributos que nos interesan
        else {
            //Casteo necesario
            Cuenta otherCuenta = (Cuenta)other;

            if (this.saldo == otherCuenta.saldo  && //mismo saldo
            (this.iban).equals(otherCuenta.iban) && //mismo iban
            (this.titular).equals(otherCuenta.titular)) return true; //mismo titular

            }

            return false;

    }

    @Override
    public int hashCode() {

        return Objects.hash(this.saldo, this.iban, this.titular);

    }

    @Override
    public String toString() {

        return "Cuenta: " + this.iban + "; titular: " + this.titular + " y el saldo es: " + this.saldo;

    }

}
