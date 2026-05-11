import adaptee.LegacyPayLib;
import adapter.LegacyPayAdapter;
import cliente.Tienda;
import target.PasarelaPago;

public class Main {
    public static void main(String[] args) {

        LegacyPayLib legacyLib = new LegacyPayLib();

        PasarelaPago adaptador = new LegacyPayAdapter(legacyLib);

        Tienda tienda = new Tienda(adaptador);

        tienda.realizarCobro(150.50, "PEN");
        tienda.realizarCobro(89.99, "USD");
    }
}
