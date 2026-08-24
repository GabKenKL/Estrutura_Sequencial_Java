import javax.swing.JOptionPane;

public class Exercicio13 {
    public static void main(String args[]){
        int dias, kilos;
        kilos = Integer.parseInt(JOptionPane.showInputDialog("Digite o peso em kilos"));
        dias = kilos * 1000 / 50;
        JOptionPane.showMessageDialog(null,"A quantidade de dias é " + dias);
    }
}
