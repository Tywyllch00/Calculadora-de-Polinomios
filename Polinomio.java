/**
 * Representa un polinomio con coeficientes y operaciones básicas.
 * @author: Carbajal Pacheco Josue, Esquivel Santana Christian 
 * @version: 05/06/2023/A.02
 */

public class Polinomio {
    private double[] coeficientes;
    
    /**
     * Crea un nuevo objeto Polinomio a partir de una cadena de texto que representa el polinomio.
     *
     * @param polinomio la cadena de texto que representa el polinomio
     */

    public Polinomio(String polinomio) {
        String[] terminos = polinomio.split("\\s+");
        coeficientes = new double[terminos.length];

        for (int i = 0; i < terminos.length; i++) {
            coeficientes[i] = Double.parseDouble(terminos[i]);
        }
    }
    
    /**
     * Crea un nuevo objeto Polinomio a partir de un arreglo de coeficientes.
     *
     * @param coeficientes el arreglo de coeficientes del polinomio
     */

    public Polinomio(double[] coeficientes) {
        this.coeficientes = coeficientes;
    }
    
    /**
     * Realiza la operación de suma de dos polinomios.
     *
     * @param otro el otro polinomio a sumar
     * @return el resultado de la suma de los polinomios
     */

    public Polinomio sumar(Polinomio otro) {
        int maxGrado = Math.max(coeficientes.length, otro.coeficientes.length);
        double[] resultadoCoeficientes = new double[maxGrado];

        for (int i = 0; i < coeficientes.length; i++) {
            resultadoCoeficientes[i] += coeficientes[i];
        }

        for (int i = 0; i < otro.coeficientes.length; i++) {
            resultadoCoeficientes[i] += otro.coeficientes[i];
        }

        return new Polinomio(resultadoCoeficientes);
    }
    
    /**
     * Realiza la operación de resta de dos polinomios.
     *
     * @param otro el otro polinomio a restar
     * @return el resultado de la resta de los polinomios
     */

    public Polinomio restar(Polinomio otro) {
        int maxGrado = Math.max(coeficientes.length, otro.coeficientes.length);
        double[] resultadoCoeficientes = new double[maxGrado];

        for (int i = 0; i < coeficientes.length; i++) {
            resultadoCoeficientes[i] += coeficientes[i];
        }

        for (int i = 0; i < otro.coeficientes.length; i++) {
            resultadoCoeficientes[i] -= otro.coeficientes[i];
        }

        return new Polinomio(resultadoCoeficientes);
    }
    
    /**
     * Realiza la operación de multiplicación de dos polinomios.
     *
     * @param otro el otro polinomio a multiplicar
     * @return el resultado de la multiplicación de los polinomios
     */

    public Polinomio multiplicar(Polinomio otro) {
        int resultadoGrado = coeficientes.length + otro.coeficientes.length - 1;
        double[] resultadoCoeficientes = new double[resultadoGrado];

        for (int i = 0; i < coeficientes.length; i++) {
            for (int j = 0; j < otro.coeficientes.length; j++) {
                resultadoCoeficientes[i + j] += coeficientes[i] * otro.coeficientes[j];
            }
        }

        return new Polinomio(resultadoCoeficientes);
    }
    
    /**
     * Realiza la multiplicación del polinomio por un escalar.
     *
     * @param escalar el escalar por el que se multiplicará el polinomio
     * @return el resultado de la multiplicación del polinomio por el escalar
     */

    public Polinomio multiplicarPorEscalar(double escalar) {
        double[] resultadoCoeficientes = new double[coeficientes.length];

        for (int i = 0; i < coeficientes.length; i++) {
            resultadoCoeficientes[i] = coeficientes[i] * escalar;
        }

        return new Polinomio(resultadoCoeficientes);
    }
    
    /**
     * Evalúa el polinomio para un valor dado.
     *
     * @param x el valor para el cual se evalúa el polinomio
     * @return el resultado de evaluar el polinomio en el valor dado
     */

    public double evaluar(double x) {
        double resultado = 0;

        for (int i = 0; i < coeficientes.length; i++) {
            resultado += coeficientes[i] * Math.pow(x, i);
        }

        return resultado;
    }
    
    /**
     * Evalúa el polinomio invertido para un valor dado.
     *
     * @param x el valor para el cual se evalúa el polinomio invertido
     * @return el resultado de evaluar el polinomio invertido en el valor dado
     */
    
    public double resevaluar(double x) {
        double resultado = 0;
        
        invertirArreglo(coeficientes);

        for (int i = 0; i < coeficientes.length; i++) {
            resultado += coeficientes[i] * Math.pow(x, i);
        }

        return resultado;
    }
    
    /**
     * Invierte el orden de los elementos en un arreglo.
     *
     * @param arreglo el arreglo a invertir
     */

    public static void invertirArreglo(double[] arreglo) {
        int inicio = 0;
        int fin = arreglo.length - 1;
        
        while (inicio < fin) {
            
            double temp = arreglo[inicio];
            arreglo[inicio] = arreglo[fin];
            arreglo[fin] = temp;
            
            
            inicio++;
            fin--;
        }
    }
    
    /**
     * Devuelve una representación en cadena del polinomio.
     *
     * @return la representación en cadena del polinomio
     */
    
    public String toString() {
        StringBuilder builder = new StringBuilder();
        
         invertirArreglo(coeficientes);

        for (int i = coeficientes.length - 1; i >= 0; i--) {
            if (coeficientes[i] != 0) {
                if (coeficientes[i] > 0 && builder.length() > 0) {
                    builder.append("+");
                }

                if (i > 1) {
                    builder.append(coeficientes[i]).append("x^").append(i).append(" ");
                } else if (i == 1) {
                    builder.append(coeficientes[i]).append("x").append(" ");
                } else {
                    builder.append(coeficientes[i]);
                }
            }
        }

        return builder.toString();
    }
    
} 