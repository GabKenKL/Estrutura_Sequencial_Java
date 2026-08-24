import javax.swing.JOptionPane;

public class Exercicio1 {
    public static void main(String args[]){
        int lado, area;
        lado = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do lado: "));
        area = lado * lado;
        JOptionPane.showMessageDialog(null,"A área equivale a " + area);
    }
}
