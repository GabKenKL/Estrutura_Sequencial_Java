import javax.swing.JOptionPane;

public class Exercicio8 {
    public static void main(String args[]){
        float deposito, lucro;
        deposito = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do depósito: "));
        lucro = deposito * 1.3f;
        JOptionPane.showMessageDialog(null,"O valor do lucro foi de R$" + lucro);
    }
    
}
