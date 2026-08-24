import javax.swing.JOptionPane;
public class Exercicio5 {
    public static void main(String args[]){
        float A, B, C, R1, R2, DISC;
        A = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de A: "));
        B = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de B: "));
        C = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de C: "));
        DISC = (B * B) - (4 * A * C);
        R1 =(float) ((-B + Math.sqrt(DISC)) / (2 * A));
        R2 =(float) ((-B - Math.sqrt(DISC)) / (2 * A));
        JOptionPane.showMessageDialog(null,"O valor das raízes são: " + R1 + " e " + R2);
    }
    
}
