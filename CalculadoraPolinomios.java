import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Clase principal que contiene el método main para ejecutar la Calculadora de Polinomios.
 * @author: Carbajal Pacheco Josue, Esquivel Santana Chri7 stian 
 * @version: 05/06/2023/A.02
 */

public class CalculadoraPolinomios {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new CalculadoraGUI();
            }
        });
    }
}

/**
 * Clase que representa la interfaz gráfica de la Calculadora de Polinomios.
 */

class CalculadoraGUI extends JFrame {
    private JTextField polinomio1Field;
    private JTextField polinomio2Field;
    private JTextArea resultadoPoli;
    private JCheckBox mostrarGraficaCheckBox;
    private Graficar graficar;
    
    /**
     * Crea una instancia de la CalculadoraGUI y configura los componentes de la interfaz gráfica.
     */

    public CalculadoraGUI() {
        setTitle("Calculadora de Polinomios");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6,3));

        panel.add(new JLabel("Ingresar separados por un espacio solo los coeficientes (a,b,c,...) del polinomio de la forma  ax^n+bx+c.  ")); 
        panel.add(new JLabel("Ejemplo: 2x^3-4x+5, Ingresar: 2 0 -4 5  ")); 
        
        panel.add(new JLabel("Polinomio 1:"));
        polinomio1Field = new JTextField();
        panel.add(polinomio1Field);

        panel.add(new JLabel("Polinomio 2:"));
        polinomio2Field = new JTextField();
        panel.add(polinomio2Field);

        JButton sumarButton = new JButton("Sumar");
        sumarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    realizarOperacion(Operacion.SUMA);
                    } catch (NumberFormatException ex) {
                      JOptionPane.showMessageDialog(CalculadoraGUI.this, "Ingrese números válidos en los polinomios");
                }
            }
        });
        panel.add(sumarButton);

        JButton restarButton = new JButton("Restar");
        restarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               try {
                    realizarOperacion(Operacion.RESTA);
                   } catch (NumberFormatException ex) {
                     JOptionPane.showMessageDialog(CalculadoraGUI.this, "Ingrese números válidos en los polinomios");
                }
            }
        });
        panel.add(restarButton);

        JButton multiplicarButton = new JButton("Multiplicar");
        multiplicarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    realizarOperacion(Operacion.MULTIPLICACION);
                    } catch (NumberFormatException ex) {
                      JOptionPane.showMessageDialog(CalculadoraGUI.this, "Ingrese números válidos en los polinomios");
                }
            }
        });
        panel.add(multiplicarButton);

        JButton multiplicarEscalarButton = new JButton("Multiplicar por Escalar");
        multiplicarEscalarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    realizarOperacion(Operacion.MULTIPLICACION_ESCALAR);
                    } catch (NumberFormatException ex) {
                      JOptionPane.showMessageDialog(CalculadoraGUI.this, "Ingrese un número válido en el escalar");
                }
            }
        });
        panel.add(multiplicarEscalarButton);
        

        JButton evaluarpolinomioButton = new JButton("Evaluar Polinomio");
        evaluarpolinomioButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    realizarOperacion(Operacion.EVALUAR);
                    } catch (NumberFormatException ex) {
                      JOptionPane.showMessageDialog(CalculadoraGUI.this, "Ingrese un número válido en el escalar");
                }
            }
        });
        panel.add(evaluarpolinomioButton);

        mostrarGraficaCheckBox = new JCheckBox("Mostrar gráfica");
        panel.add(mostrarGraficaCheckBox);

        add(panel, BorderLayout.NORTH);

        resultadoPoli = new JTextArea();
        resultadoPoli.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultadoPoli);
        scrollPane.setPreferredSize(new Dimension(100, 50));
        add(scrollPane, BorderLayout.CENTER);

        graficar = new Graficar();
        add(graficar, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
     /**
     * Realiza la operación seleccionada en la interfaz gráfica y actualiza los resultados y la gráfica.
     *
     * @param operacion La operación a realizar.
     */

    private void realizarOperacion(Operacion operacion) {
        String polinomio1 = polinomio1Field.getText().trim();
        String polinomio2 = polinomio2Field.getText().trim();

        Polinomio p1 = new Polinomio(polinomio1);
        Polinomio p2 = new Polinomio(polinomio2);

        Polinomio resultado;
        double resultadoev;
        switch (operacion) {
            case SUMA:
                resultado = p1.sumar(p2);               
                break;
            case RESTA:
                resultado = p1.restar(p2);
                break;
            case MULTIPLICACION:
                resultado = p1.multiplicar(p2);
                break;
            case MULTIPLICACION_ESCALAR:
                String escalarStr = JOptionPane.showInputDialog("Ingrese el escalar:");
                double escalar = Double.parseDouble(escalarStr);
                resultado = p1.multiplicarPorEscalar(escalar);
                break;
            case EVALUAR:
                String evaStr = JOptionPane.showInputDialog("Ingrese el Numero para Evaluar:");
                double numevaluar = Double.parseDouble(evaStr);
                resultadoev = p1.resevaluar(numevaluar);
                String resultadoeva = String.valueOf(resultadoev);
                Polinomio pr = new Polinomio(resultadoeva);
                resultado = pr;
                break;
            default:
                return;
        }

        resultadoPoli.setText(resultado.toString());

        if (mostrarGraficaCheckBox.isSelected()) {
            graficar.graficarPolinomio(resultado);
        } else {
            graficar.limpiarGrafica();
        }
    }
}

/**
 * Enumeración que define las operaciones posibles en la Calculadora de Polinomios.
 */

enum Operacion {
    SUMA,
    RESTA,
    MULTIPLICACION,
    MULTIPLICACION_ESCALAR,
    EVALUAR
}