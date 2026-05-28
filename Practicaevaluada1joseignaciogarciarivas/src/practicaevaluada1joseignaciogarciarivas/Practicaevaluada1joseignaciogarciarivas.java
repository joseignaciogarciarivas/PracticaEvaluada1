/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicaevaluada1joseignaciogarciarivas;

import javax.swing.JOptionPane;

/**
 *
 * @author Laboratorio
 */
public class Practicaevaluada1joseignaciogarciarivas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String Nombre = JOptionPane.showInputDialog("Digite su nombre: ");
    String Apellido = JOptionPane.showInputDialog("Digite su apellido: ");
    double salario = Double.parseDouble(JOptionPane.showInputDialog("Digite su Salario Mensual:"));
    
    if(salario>2373000){
        double MontoSEM = salario * 0.0925;
        JOptionPane.showMessageDialog(null, "Monto de SEM:"+ MontoSEM);
        double MontoIVM = salario * 0.0508;
        JOptionPane.showMessageDialog(null, "Monto de IVM:"+ MontoIVM);
        double impsalario = salario-2373000;
        double impsalariocomp = impsalario * 0.2;
         JOptionPane.showMessageDialog(null, "Impuesto de salario:"+ impsalariocomp);
        double asociacion = salario * 0.025;
         JOptionPane.showMessageDialog(null, "Monto de Asociacion Empleados:"+ asociacion);
        double salariocompleto = salario - MontoSEM - MontoIVM - impsalariocomp - asociacion;
        JOptionPane.showMessageDialog(null, "Salario de empleado es: "+ salariocompleto);
    }
}
}
