import javax.swing.JOptionPane;

public class Exercicio6 {
    public static void main(String arg[]){
        int x, y, z;
        x = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de x que será trocado pelo de y: "));
        y = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de y agora: "));
        z = x;
        x = y;
        y = z;
        JOptionPane.showMessageDialog(null,"O valor em x agora é " + x + " e em y é " + y);
    }
}
