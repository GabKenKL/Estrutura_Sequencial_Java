import javax.swing.JOptionPane;

public class Exercicio2 {
    public static void main (String args[]){
        float salario, salario_novo;
        salario = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor inicial do salário: "));
        salario_novo = salario * 1.15f;
        JOptionPane.showMessageDialog(null,"O valor do salário novo é R$" + salario_novo);
    }
}
