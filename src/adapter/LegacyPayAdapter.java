package adapter;

import adaptee.LegacyPayLib;
import target.PasarelaPago;

public class LegacyPayAdapter implements PasarelaPago {
    private final LegacyPayLib legacyLib;
    public LegacyPayAdapter(LegacyPayLib legacyLib) {
        this.legacyLib = legacyLib;
    }
    @Override
    public void procesarPago(double monto, String moneda) {
        int centavos = (int) Math.round(monto * 100);
        System.out.println("[LegacyPayAdapter] Adaptando... Soles: " + monto + "-> Centavos: " + moneda);
        legacyLib.realizarTransaccion(centavos, moneda);
    }

}
