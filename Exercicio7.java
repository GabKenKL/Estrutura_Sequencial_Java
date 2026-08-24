import javax.swing.JOptionPane;

public class Exercicio7 {
    public static void main(String args[]){
        float c, l, a, v;
        c = Integer.parseInt(JOptionPane.showInputDialog("Digite o comprimento: "));
        l = Integer.parseInt(JOptionPane.showInputDialog("Digite a largura: "));
        a = Integer.parseInt(JOptionPane.showInputDialog("Digite a altura: "));
        v = c * l * a;
        JOptionPane.showMessageDialog(null,"O valor do volume é " + v);
    }
}
