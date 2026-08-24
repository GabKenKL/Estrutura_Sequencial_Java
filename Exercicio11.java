import javax.swing.JOptionPane;

public class Exercicio11 {
    public static void main(String args[]){
        float raio, c;
        raio = Integer.parseInt(JOptionPane.showInputDialog("O valor do raio é: "));
        c = 2 * 3.14f * raio;
        JOptionPane.showMessageDialog(null,"O valor do comprimento é " + c);
    }
    
}
