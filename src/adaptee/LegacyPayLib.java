package adaptee;

public class LegacyPayLib {
        public void realizarTransaccion(int centavos, String codigoDivisa){
            System.out.println("[LegacyPayLib] Realizando transaccion en sistema antiguo... Centavos:"+ centavos + ", Divisa: " + codigoDivisa);
        }
}
