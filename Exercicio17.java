import javax.swing.JOptionPane;

public class Exercicio17 {
    public static void main(String args[]){
        float l, t, d, v;
        t = Integer.parseInt(JOptionPane.showInputDialog("Tempo: "));
        v = Integer.parseInt(JOptionPane.showInputDialog("Velocidade: "));
        d = v * t;
        l = d / 12;
        JOptionPane.showMessageDialog(null,"A quantidade em litros é de " + l + "L.");
    }
}
