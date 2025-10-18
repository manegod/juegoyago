package juegoyago;

import java.awt.Color;
import java.awt.Container;

import javax.swing.JFrame;


public class Game {
	
	JFrame window; //para la ventana donde se muestra el juego 
	Container con;
	
	public static void main(String[] args) {
		
		new Game();
		

	}
	
	public Game() {
		//todo para hacer la ventana uwu
		window = new JFrame();
		window.setSize(1600,1200);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
		window.getContentPane().setBackground(Color.white);		
		window.setLayout(null);
		window.setVisible(true); //para que la ventana que creaste sea realmente visible
		con = window.getContentPane();
		
		
	}

}
