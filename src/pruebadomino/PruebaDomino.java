/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pruebadomino;

import javax.swing.JOptionPane;

/**
 *
 * @author nelso
 */
public class PruebaDomino {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, 
    "¡Bienvenido/a!. \n\nEn la ventana a continuación usted podrá elegir a su oponente\ny también la cantidad de fichas con las que desea jugar.\n\nPuede accesar al manual de usuario pegando\nel siguiente link en su navegador.",
    null, JOptionPane.INFORMATION_MESSAGE);
    String [] opciones = {"6|6", "7|7", "8|8"} ;
    String modoDeJuego = (String) JOptionPane.showInputDialog(null, 
    "Selecione la cantidad de fichas con las que jugará.", "Modo de juego",JOptionPane.QUESTION_MESSAGE,null, opciones, opciones [0]);
    String [] opciones2 = {"la computadora", "otra persona"} ;
    String oponente = (String) JOptionPane.showInputDialog(null, 
    "Su oponente será...", "Oponente",JOptionPane.QUESTION_MESSAGE,null, opciones2, opciones [0]);

    System.out.println(modoDeJuego);
    System.out.println(oponente); 
    
        boolean empezar = true;

        while(empezar = true){

            Partida partida1 =new Partida();
            Player jugador1 =new Player();
            Player jugador2 =new Player();

            partida1.setMazo();

            jugador1.repartirFichasAP1(partida1.getMazo());
            jugador2.repartirFichasAP2(partida1.getMazo());
            jugador2.comerFicha(partida1.getMazo(),14);
            jugador2.comerFicha(partida1.getMazo(),15);

            jugador1.imprimirMano();
            System.out.println (jugador1.detectarFichasDobles());
            System.out.println();
            jugador2.imprimirMano();
            System.out.println (jugador2.detectarFichasDobles());
            System.out.println (jugador2.sumarPuntos());

            Ficha buenosDias = jugador2.solicitarFicha();
            System.out.println(buenosDias.getGrafico());
            
        

        }



    }
}
    

