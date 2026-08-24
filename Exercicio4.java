import javax.swing.JOptionPane;

public class Exercicio4 {
    public static void main (String args[]){
        float tempc, tempf;
        tempc = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor da temperatura em °C: "));
        tempf = (9 * tempc + 160) / 5;
        JOptionPane.showMessageDialog(null,"O valor é " + tempf + "°F");
    }
        
}
