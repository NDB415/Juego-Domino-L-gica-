/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebadomino;

import javax.swing.JOptionPane;

/**
 *
 * @author nelso
 */
public class Player {
	private Ficha mano[]; /*!< arreglo con las fichas que tiene el jugador actualmente*/
	private int puntos; /*!< indica los puntos del jugador*/
	
	/*! \brief Constructor por omision.
	 * 
	 * Crea el arreglo de la mano del jugador con 28 espacios.
	*/
	public Player (){
        mano = new Ficha[28];
    }

    /*! \brief Coloca en la mano del primer jugador 7 fichas.
	 * 
   	\param baraja arreglo sobre el cual se van a tomar las fichas que se le entregarán al jugador 1.
	*/
	public void repartirFichasAP1 (Ficha [] baraja){
		 for (int i = 0; i<7; i++){
		 	mano[i]=baraja[i];
		 }
	}   

	/*! \brief Coloca en la mano del segundo jugador 7 fichas.
	 * 
   	\param baraja sobre la cual se van a tomar las fichas que se le entregarán al jugador 2. 
	*/
	public void repartirFichasAP2 (Ficha [] baraja){
		for (int i = 7; i<14; i++){
		 	mano[i-7]=baraja[i];
		 }
	}   

	/*! \brief Cuenta cuantas fichas hay en la mano del jugador.
	 * 
   	\return int numero de fichas del jugador.
	*/
	public int contarCasillasOcupadas (){
		int contador = 0;
		for (int i=0; i<mano.length; i++){
			if (mano [i]!=null){
				contador++;
			}
		}
		return contador;
	}

	/*! \brief Agrega un ficha de las del pozo a la mano del jugador.
	 * 
   	 \param baraja sobre la cual se va a tomar la ficha que se entregará al jugador.
   	 \param contador indica cual ficha se tomará del pozo para entregarsela al jugador. 
	*/
	public void comerFicha (Ficha [] baraja, int contador) {
		mano[contarCasillasOcupadas()]=baraja[contador]; 
	}

	/*! \brief Detecta la mayor ficha doble en la mano del jugador.
	 * 
	 * Una ficha doble es aquella cuyo primerNumero es igual a su segundoNumero. Si no hay fichas dobles en la mano 
	 * del jugador, el metodo retorna un -1. Si sí las hay, retorna cual es el primerNumero de la ficha doble de mayor
	 * denominación. 
   	 \return int mayor ficha doble de la mano del jugador o -1 si no hay fichas dobles.
	*/
	public int detectarFichasDobles (){
		int resultado=-1;
		for (int i=0; i<contarCasillasOcupadas();i++){
			if (mano[i].getNumero(true)==mano[i].getNumero(false)){
				if (mano[i].getNumero(true)>resultado)
				resultado = mano[i].getNumero(true);
			}
		}
		return resultado;
	}

	/*! \brief Retorna la mano del jugador (como arreglo).
	 * 
   	 \return int atributo mano.
	*/
	public Ficha [] getMano (){
		return mano;
	}

	/*! \brief Retorna una ficha especifica de la mano.
	 * 
  	 \param cualFicha índice de la ficha que se desea retornar (con respecto al arreglo mano).
   	 \return Ficha ficha solicitada.
	*/
	public Ficha getFicha (int cualFicha){
		return mano[cualFicha];
	}

	/*public Ficha ponerFicha (){ 
		String fichasJugables = new String (contarCasillasOcupadas()) 
		for (int i=; i<contarCasillasOcupadas, i++) {
			fichasJugables[i] = mano[i].getGrafico();
		}
		String respuesta= (String) JOptionPane.showInputDialog(null, 
		"Seleccione la ficha que desea jugar", "Opciones",JOptionPane.QUESTION_MESSAGE,null, jugador1.getMano(),jugador1.getFicha(1));
		System.out.println(RespuestaJugador.getGrafico());
		for (int i=0; i<fichasJugables.length; i++){
			fichasJugables[i].getGrafico == respuesta;
		}		
	} */

	/*! \brief suma los "puntos" de totales en la mano de un jugador
	 * 
	 * suma los atributos primerNumero y segundoNumero de todas las fichas en la mano. Por ejemplo, si se tiene la mano
	 * [1|5], [1|4], [6|1] el metodo sumará 1+5+1+4+6+1 y retornará 18.
   	 \return int puntos totales de la mano
	*/
	public int sumarPuntos (){
		int contador = 0;
		for (int i=0; i<contarCasillasOcupadas(); i++){
			contador += mano[i].getNumero(true)+mano[i].getNumero(false);
		}
		return contador;
	} 
	/*! \brief imprime los graficos de las fichas que están en la mano.
	 * 
	*/
	public void imprimirMano () {
		for (int i=0; i<contarCasillasOcupadas(); i++){
			System.out.print (mano[i].getGrafico());
		}
	}

	public Ficha solicitarFicha () {
		String [] graficoMano = new String [mano.length];
		Ficha resultado= null;
		for (int i=0; i<contarCasillasOcupadas(); i++){
			graficoMano[i]=mano[i].getGrafico();
		}
		String fichaElegida = (String) JOptionPane.showInputDialog(null, 
		"Selecione la ficha que desea jugar.", null, JOptionPane.QUESTION_MESSAGE, null, graficoMano, graficoMano [0]);
		for (int i=0; i<contarCasillasOcupadas(); i++) {
			if (fichaElegida==mano[i].getGrafico()) {
				resultado = mano [i];
			}
		}
		return resultado;
	}

}
