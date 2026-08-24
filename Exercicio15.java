import javax.swing.JOptionPane;

public class Exercicio15 {
    public static void main(String args[]){
        float cat1, cat2, hip;
        cat1 = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do primeiro cateto: "));
        cat2 = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do primeiro cateto: "));
        hip = (float) Math.sqrt(Math.pow(cat1,2) + Math.pow(cat2,2));
        JOptionPane.showMessageDialog(null,"O valor da hipotenusa é " + hip);
    }
    
}
