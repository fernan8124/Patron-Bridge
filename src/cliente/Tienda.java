package cliente;

import target.PasarelaPago;

public class Tienda {
    private final PasarelaPago pago;

    public Tienda(PasarelaPago pago) {
        this.pago = pago;
    }


    public void realizarCobro(double monto, String moneda) {
        System.out.println("[Tienda] Adaptando... Soles: " + monto + "-> Centavos: " + moneda);
        pago.procesarPago(monto, moneda);
    }
}
