
import java.util.*;

public class Banco {
    
    //Generamos mapa y lista con todas las cuentas del banco
    private Map<String, Cuenta> cuentasMap = new HashMap<>();

    private List<Cuenta> listaCuentas = new ArrayList<>();

    //Añadimos una cuenta tanto al mapa como a la lista
    public void sumarCuenta(Cuenta cuenta) {

        cuentasMap.put(cuenta.getIban(), cuenta);

        listaCuentas.add(cuenta);

    }

    //Método que ordena la lista de cuentas por saldo (parámetros del compareTo)
    public void ordenarCuentas() {

        listaCuentas.sort(null);

    }

    //Métodos getters y setters
    public Map<String, Cuenta> getCuentasMap() {
        return cuentasMap;
    }

    public void setCuentasMap(Map<String, Cuenta> cuentasMap) {
        this.cuentasMap = cuentasMap;
    }

    public List<Cuenta> getListaCuentas() {
        return listaCuentas;
    }

    public void setListaCuentas(List<Cuenta> listaCuentas) {
        this.listaCuentas = listaCuentas;
    }

}
