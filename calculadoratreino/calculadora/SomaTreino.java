package calculadora;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.FlowLayout;
import javax.swing.JTextField;
import javax.swing.JPanel;
import java.awt.GridLayout;


public class SomaTreino {
    public static void main(String[] args) {
        JFrame janela = new JFrame("Calculadora Java");
        janela.setSize(400,200);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setLayout(new GridLayout(3,1));

        JButton btnSoma = new JButton("+");
        JButton btnSubtracao = new JButton("-");
        JButton btnMultiplicacao = new JButton("*");
        JButton btnDivisao = new JButton("/");

        JPanel painelvalores = new JPanel();
        JPanel paineloperadores = new JPanel();
        JPanel painelresultado = new JPanel();

        paineloperadores.setLayout(new FlowLayout());
        JTextField txtN1 = new JTextField(5);
        JTextField txtN2 = new JTextField(5);

        JLabel valor1 = new JLabel("Valor 1");
        JLabel valor2 = new JLabel("Valor 2");
        JLabel resultado = new JLabel("Resultado");
        JLabel inicial = new JLabel("0");

        paineloperadores.add(btnSoma);
        paineloperadores.add(btnSubtracao);
        paineloperadores.add(btnMultiplicacao);
        paineloperadores.add(btnDivisao);

        janela.add(painelvalores);
        janela.add(paineloperadores);
        janela.add(painelresultado);
        //Painel Valores

        painelvalores.add(valor1);
        painelvalores.add(txtN1);
        painelvalores.add(valor2);
        painelvalores.add(txtN2);

        //Painel Resultado
        painelresultado.add(resultado);
        painelresultado.add(inicial);

        //SOMA
        btnSoma.addActionListener(e ->{
            int n1= Integer.parseInt(txtN1.getText());
            int n2= Integer.parseInt(txtN2.getText());
            int soma = n1+n2;
            inicial.setText(String.valueOf(soma));
        
        });

        //Subtração
        btnSubtracao.addActionListener(e ->{
            int n1 = Integer.parseInt(txtN1.getText());
            int n2 = Integer.parseInt(txtN2.getText());
            int sub = n1-n2;
            inicial.setText(String.valueOf(sub));
        });

        //Multiplicação
        btnMultiplicacao.addActionListener(e ->{
            int n1 = Integer.parseInt(txtN1.getText());
            int n2 = Integer.parseInt(txtN2.getText());
            int multi = n1*n2;
            inicial.setText(String.valueOf(multi));
        });

        // Divisão
        btnDivisao.addActionListener(e -> {

            double n1 = Double.parseDouble(txtN1.getText());
            double n2 = Double.parseDouble(txtN2.getText());

            double div = n1 / n2;

            inicial.setText(String.valueOf(div));
        });


        janela.setVisible(true);

    }
}
