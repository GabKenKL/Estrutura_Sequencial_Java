import javax.swing.JOptionPane;

public class Exercicio3 {
    public static void main (String args[]){
        float base, altura, area;
        base = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor da base: "));
        altura = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor da altura: "));
        area = base * altura / 2;
        JOptionPane.showMessageDialog(null,"O valor da área do triângulo é de " + area);
    }
}
