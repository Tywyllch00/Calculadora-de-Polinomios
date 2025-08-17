import javax.swing.*;
import java.awt.*;

/**
 * Panel para graficar un polinomio en un sistema de coordenadas.
 *  @author: Carbajal Pacheco Josue, Esquivel Santana Christian 
 * @version: 05/06/2023/A.02
 */

public class Graficar extends JPanel {
    private static final int WIDTH = 1200;
    private static final int HEIGHT = 400;
    private static final int ORIGIN_X = WIDTH / 2;
    private static final int ORIGIN_Y = HEIGHT / 2;
    private static final int SCALE = 20;

    private double minX;
    private double maxX;
    private double minY;
    private double maxY;
    private double stepSize;
    private Polinomio polinomio;
    
     /**
     * Crea un nuevo objeto Graficar.
     * Configura las dimensiones y el color de fondo del panel.
     */

    public Graficar() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.WHITE);
    }
    
        /**
     * Grafica un polinomio en el panel.
     *
     * @param polinomio el polinomio a graficar
     */


    public void graficarPolinomio(Polinomio polinomio) {
        this.polinomio = polinomio;
        calcularRangos();
        repaint();
    }
    
    /**
     * Limpia la gráfica, eliminando cualquier polinomio graficado anteriormente.
     */

    public void limpiarGrafica() {
        polinomio = null;
        repaint();
    }
    
   /**
    * Calcula los rangos mínimo y máximo para los ejes x e y en base al polinomio actual.
    * Establece los valores de minX, maxX, minY, maxY y stepSize.
    */

    private void calcularRangos() {
        minX = -10;
        maxX = 10;
        minY = Double.MAX_VALUE;
        maxY = Double.MIN_VALUE;
        stepSize = 0.001;

        for (double x = minX; x <= maxX; x += stepSize) {
            double y = polinomio.evaluar(x);
            minY = Math.min(minY, y);
            maxY = Math.max(maxY, y);
            }
        }
    
    /**
     * Realiza la representación gráfica del polinomio en el componente gráfico.
     *
     * @param g El objeto Graphics utilizado para dibujar.
    */

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (polinomio == null) {
            return;
        }

        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(1));
        g2d.drawLine(0, ORIGIN_Y, WIDTH, ORIGIN_Y);
        g2d.drawLine(ORIGIN_X, 0, ORIGIN_X, HEIGHT);

        g2d.setFont(new Font("Times New Roman", Font.PLAIN, 10));
        g2d.setColor(Color.BLUE);

        
       for (int x = SCALE; x <= WIDTH; x += SCALE) {
       int value = (x - ORIGIN_X) / SCALE;
       g2d.drawString(Integer.toString(value), x, ORIGIN_Y - 2);
          }

       
       for (int y = SCALE; y <= HEIGHT; y += SCALE) {
       int value = (ORIGIN_Y - y) / SCALE;
       g2d.drawString(Integer.toString(value), ORIGIN_X + 2, y);
          }
        
        

        g2d.setColor(Color.ORANGE);
        g2d.setStroke(new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{2}, 0));
        for (int x = ORIGIN_X - SCALE; x >= 0; x -= SCALE) {
            g2d.drawLine(x, 0, x, HEIGHT);
        }
        for (int x = ORIGIN_X + SCALE; x <= WIDTH; x += SCALE) {
            g2d.drawLine(x, 0, x, HEIGHT);
        }
        for (int y = ORIGIN_Y - SCALE; y >= 0; y -= SCALE) {
            g2d.drawLine(0, y, WIDTH, y);
        }
        for (int y = ORIGIN_Y + SCALE; y <= HEIGHT; y += SCALE) {
            g2d.drawLine(0, y, WIDTH, y);
        }

        g2d.setColor(Color.RED);
        g2d.setStroke(new BasicStroke(2));

        for (double x = minX; x <= maxX; x += stepSize) {
            double y = polinomio.evaluar(x);
            int screenX = (int) (ORIGIN_X + x * SCALE);
            int screenY = (int) (ORIGIN_Y - y * SCALE);

            g2d.drawRect(screenX, screenY, 1, 1);
        }

        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 12));
        g2d.drawString("x", WIDTH - 15, ORIGIN_Y - 5);
        g2d.drawString("y", ORIGIN_X + 5, 12);

        g2d.setFont(new Font("Arial", Font.PLAIN, 10));

       

        g2d.dispose();
    }
}    