import javax.swing.JOptionPane;

public class Exercicio9 {
    public static void main(String args[]){
        int N1, N2;
        float res;
        N1 = Integer.parseInt(JOptionPane.showInputDialog("Primeiro valor: "));
        N2 = Integer.parseInt(JOptionPane.showInputDialog("Segundo valor: "));
        res = (N1 + N2) * (N1 + N2);
        JOptionPane.showMessageDialog(null,"A soma dos quadrados é " + res);
    }
}
