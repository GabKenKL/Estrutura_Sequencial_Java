import javax.swing.JOptionPane;

public class exercicio12 {
    public static void main(String args[]){
        int nascimento, atual, idade, fidade;
        nascimento = Integer.parseInt(JOptionPane.showInputDialog("Digite o ano do nascimento: "));
        atual = Integer.parseInt(JOptionPane.showInputDialog("Digite o ano atual: "));
        idade = atual - nascimento;
        fidade = idade + 17;
        JOptionPane.showMessageDialog(null,"A idade atual é de " + idade + " e daqui a 17 anos terá " + fidade);
    }
}
