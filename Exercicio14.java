import javax.swing.JOptionPane;

public class Exercicio14 {
    public static void main(String args[]){
        float x, y, z;
        x = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do primeiro ângulo do triângulo: "));
        y = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do segundo ângulo do triângulo: "));
        z = 180 - x - y;
        JOptionPane.showMessageDialog(null,"O terceiro ângulo vale " + z + "°.");
    }
}
