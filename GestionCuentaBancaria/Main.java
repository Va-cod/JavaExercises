import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {

        String numeroCuenta = JOptionPane.showInputDialog("Número de cuenta:");
        String nombreTitular = JOptionPane.showInputDialog("Nombre del titular:");
        double saldoInicial = Double.parseDouble(JOptionPane.showInputDialog("Saldo inicial:"));

        CuentaBancaria cuenta = new CuentaBancaria(numeroCuenta, nombreTitular, saldoInicial);

        int opcion;

        do {
            String menu = """
            * * * * * BANCO RIWI * * * * *
            
            1. Consultar cuenta
            2. Consignar dinero
            3. Retirar dinero
            4. Consultar saldo
            5. Desactivar cuenta
            6. Salir
            """;

            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu + "\nSeleccione una opción:"));

            switch (opcion) {
                case 1:
                    JOptionPane.showMessageDialog(null, cuenta.obtenerInformacion());
                    break;
                case 2:
                    double cantidadConsignar = Double.parseDouble(JOptionPane.showInputDialog("Cantidad a consignar:"));
                    boolean consignacion = cuenta.consignar(cantidadConsignar);
                    JOptionPane.showMessageDialog(null, consignacion ? "Consignación realizada correctamente" : "No fue posible realizar la consignación");
                    break;
                case 3:
                    double cantidadRetirar = Double.parseDouble(JOptionPane.showInputDialog("Cantidad a retirar:"));
                    boolean retiro = cuenta.retirar(cantidadRetirar);
                    JOptionPane.showMessageDialog(null, retiro ? "Retiro realizado correctamente" : "No fue posible realizar el retiro");
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null,"Saldo disponible: $" + cuenta.getSaldo());
                    break;
                case 5:
                    cuenta.setIsActiva(false);
                    JOptionPane.showMessageDialog(null,"Su cuenta ha sido desactivada");
                    break;
                case 6:
                    JOptionPane.showMessageDialog(null,"Gracias por utilizar Banco Riwi");
                    break;
                default:
                    JOptionPane.showMessageDialog(null,"Ingrese una opción válida");
            }

        } while (opcion != 6);



    }
}