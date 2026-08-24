import javax.swing.JOptionPane;

public class Exercicio16 {
    public static void main(String args[]){
        float h, vh, d, n, salario, salariol, s;
        h = Integer.parseInt(JOptionPane.showInputDialog("Horas trabalhadas: "));
        vh = Integer.parseInt(JOptionPane.showInputDialog("Valor por hora: "));
        d = Integer.parseInt(JOptionPane.showInputDialog("percentual de desconto: "));
        n = Integer.parseInt(JOptionPane.showInputDialog("Número de descendentes: "));
        salario = h * vh;
        salariol = (salario - (salario * d / 100));
        s = salariol + (100 * n);
        JOptionPane.showMessageDialog(null,"O salário final é de R$" + s);
        
    }
}
