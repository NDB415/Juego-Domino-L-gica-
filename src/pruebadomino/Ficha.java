/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebadomino;

/**
 *
 * @author nelso
 */
public class Ficha {
private int primerNumero; /*!< Primer numero de la ficha*/
private int segundoNumero; /*!< Segundo numero de la ficha*/
private String graficoFicha; /*!< Linea de texto que se usara para mostrarle al jugador las fichas en el tablero */ 
private boolean invertido; /*!< Indica si la ficha invirtió los números con respecto a como fue creada originalmente


/*! \brief Constructor sobrecargado
 * 
 * Permite instanciar cada ficha, asignándole numeros y una representacion grafica
  \param primerNumero Numero entero. Dependiendo del modo de juego este estará entre 0 y 6, 7 u 8.
     \param segundoNumero Numero entero. Dependiendo del modo de juego este estará entre 0 y 6, 7 u 8.
     \param graficoFicha Forma en que se muestra en el tablero la ficha.
 */
    public Ficha (int primerNumero, int segundoNumero, String graficoFicha){
    this.primerNumero = primerNumero;
    this.segundoNumero = segundoNumero;
    this.graficoFicha = graficoFicha;
    invertido = false;
    }

/*! \brief Retorna el valor de uno de los numeros de la ficha.
 * 
    \param cualNumero permite elegir cual de los dos numeros de la ficha se va a retornar.
 \return int primer o segundo numero de la ficha.
*/
    public int getNumero (boolean cualNumero) {
    int resultado;
    if (cualNumero) {
    resultado = primerNumero;
    }
    else {
    resultado = segundoNumero;
    }
    return resultado;
    }

/*! \brief Retorna el string que contiene la representación grafica de la ficha que se usará en el tablero.
 * 
 \return String hilera con el "dibujo" de la ficha.
*/

    public String getGrafico (){
    return graficoFicha;
    }


/*! \brief invierte los números y el grafico de la ficha
 * 
 * intercambia el valor de las variables primerNumero y segundoNumero. Además cambia el gráfico para que este coincida 
 * con los nuevos valores.
 */
    public void invertirFicha (){
    int memoria =primerNumero;
    primerNumero = segundoNumero;
    segundoNumero = memoria;
    graficoFicha = " [" +primerNumero+"|"+segundoNumero+"] ";
    invertido =!invertido;
} 

}
