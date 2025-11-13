import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int cedulaG = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cédula del gerente:"));
        String nombreG = JOptionPane.showInputDialog("Ingrese el nombre del gerente:");
        String telefonoG = JOptionPane.showInputDialog("Ingrese el teléfono del gerente:");
        String direccionG = JOptionPane.showInputDialog("Ingrese la dirección del gerente:");
        String correoG = JOptionPane.showInputDialog("Ingrese el correo del gerente:");

        Gerente g = new Gerente(cedulaG, nombreG, telefonoG, direccionG, correoG);

        int idS = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID de la sucursal:"));
        String direccionS = JOptionPane.showInputDialog("Ingrese la dirección de la sucursal:");

        Sucursal s = new Sucursal(idS, direccionS, g);

        int idC = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID del cliente:"));
        String nombreC = JOptionPane.showInputDialog("Ingrese el nombre del cliente:");
        String telefonoC = JOptionPane.showInputDialog("Ingrese el teléfono del cliente:");
        String correoC = JOptionPane.showInputDialog("Ingrese el correo del cliente:");
        double saldoC = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el saldo del cliente:"));

        Cliente c = new Cliente(idC, nombreC, telefonoC, correoC, saldoC);

        JOptionPane.showMessageDialog(null,
                "Datos Registrados\n\n" +
                        "Gerente:\n" +
                        "Cédula: " + g.getCedula() + "\n" +
                        "Nombre: " + g.getNombre() + "\n" +
                        "Teléfono: " + g.getTelefono() + "\n" +
                        "Dirección: " + g.getDireccion() + "\n" +
                        "Correo: " + g.getCorreo() + "\n\n" +
                        "Sucursal:\n" +
                        "ID: " + s.getId() + "\n" +
                        "Dirección: " + s.getDireccion() + "\n" +
                        "Gerente: " + s.getGerente().getNombre() + "\n\n" +
                        "Cliente:\n" +
                        "ID: " + c.getId() + "\n" +
                        "Nombre: " + c.getNombre() + "\n" +
                        "Teléfono: " + c.getTelefono() + "\n" +
                        "Correo: " + c.getCorreo() + "\n" +
                        "Saldo: " + c.getSaldo()
        );
    }
}