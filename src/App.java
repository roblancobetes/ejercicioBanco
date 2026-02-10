
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {

        Cuenta cuenta1 = new Cuenta(3000, "ES123", "Ana");

        Cuenta cuenta2 = new Cuenta(1234, "ES1234", "Pepe");

        Cuenta cuenta3 = new Cuenta(8000, "ES1235", "Iker");

        Cuenta cuenta4 = new Cuenta(5000000, "ES1263", "Juli");

        Cuenta cuenta5 = new Cuenta(5000000, "ES1263", "Juli");

        Banco miBanco = new Banco();

        miBanco.sumarCuenta(cuenta1);
        miBanco.sumarCuenta(cuenta2);
        miBanco.sumarCuenta(cuenta3);
        miBanco.sumarCuenta(cuenta4);

        miBanco.ordenarCuentas();

        List<Cuenta> listaCuentas = miBanco.getListaCuentas();;

        for (Cuenta cuenta: listaCuentas) {

            System.out.println(cuenta.getSaldo());

        }

        System.out.println(cuenta4.equals(cuenta5));

        System.out.println(cuenta1.hashCode());

        System.out.println(cuenta2.hashCode());

        System.out.println(cuenta1.toString());

        System.out.println(cuenta2.toString());

        System.out.println(cuenta1.equals(cuenta2));

    }
}
