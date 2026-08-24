import javax.swing.JOptionPane;

public class Exercicio10 {
    public static void main(String args[]){
        float n1, n2, res;
        n1 = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro valor: "));
        n2 = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo valor: "));
        res = n1 - n2;
        JOptionPane.showMessageDialog(null,"A diferença entre " + n1 + " e " + n2 + " é " + res);
    }
}
