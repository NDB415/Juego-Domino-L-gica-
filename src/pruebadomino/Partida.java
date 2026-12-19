/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebadomino;

/**
 *
 * @author nelso
 */
public class Partida{

//Creamos un arreglo que sirva como tablero
private Ficha tablero [];
private Ficha [] mazo;


public Partida () {
tablero = new Ficha [55];
mazo = new Ficha [28];
}

    public void setMazo (){
        Ficha [] x = new Ficha [28];
        int contador = 0; 
        for (int i=0; i<7; i++){
        for (int j=0; j<i+1; j++){
            String grafico = " ["+j+"|"+i +"] ";
            Ficha ficha = new Ficha (j, i, grafico);
            x[contador] = ficha;
            contador++;
            }
        }

        for (int i=0; i<x.length; i++){
        int numeroAleatorio = (int) (Math.random()*27);
        Ficha memoria = x[i];
        x[i]=x[numeroAleatorio];
        x[numeroAleatorio]=memoria;
        }
        mazo = x;

    }

    public Ficha [] getMazo (){
    return mazo;
    }


//La casilla 28 del tablero será donde se coloque la primera ficha
//Casilla 28 será la ficha inicial
//Ficha fichaInicial = new Ficha();

/*public void colocarFichaIzquierda(int valorFicha) {
//Creo un contador que se mantenga por debajo de 28
for(int i = 1; i < 28; i++) {
        if (tablero[28 - i] == null) {
        //El valor de tablero[28 - i] será igual al int de valorFicha
        //Y valorFicha será insertado con un JOption.Pane
            tablero[28 - i] = valorFicha; // Colocar ficha a la izquierda de la casilla 28
        } 
       }
    }



public static void main (String [] args){

Partida prueba = new Partida();
prueba.colocarFichaIzquierda(Integer.parseInt(JOptionPane.showInputDialog("¿Cual ficha quiere colocar?")));

}
*/
}
