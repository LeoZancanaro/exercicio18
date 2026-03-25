
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        String nome = JOptionPane.showInputDialog("Qual o seu nome?");
        float preco = Float.parseFloat(JOptionPane.showInputDialog("Qual o preço do produto?"));
        char categoria = JOptionPane.showInputDialog("Qual a categoria do seu produto? \nA, B, C, D ou E").charAt(0);

        char categoriamaiusculo = Character.toUpperCase(categoria);

        float resultado = 0.0f;
        switch (categoriamaiusculo) {
            case 'A' -> resultado = preco - preco * 0.10f;

            case 'B' -> resultado = preco - preco * 0.15f;

            case 'C' -> resultado = preco - preco * 0.20f;

            case 'D' -> resultado = preco - preco * 0.25f;

            case 'E' -> resultado = preco - preco * 0.50f;

            default -> {
                JOptionPane.showMessageDialog(null, "Categoria inválida");
                return;
            }
        }

        JOptionPane.showMessageDialog(null, String.format("O preço final do produto é: R$ %.2f", resultado));
    }
}
