package Parchis;

import java.util.*;

public class Partida {
	private ArrayList<String> jugadores = new ArrayList<>();
	private int turnoActual =  0;
	private boolean terminada = false;
	private HashMap<String, int[]> piezas = new HashMap<String, int[]>();
	
	public synchronized void addJugador(String nombre) {
		jugadores.add(nombre);
		piezas.put(nombre, new int[]{0,0,0,0});
	}
	
	public synchronized boolean turnoActual(String nombre) {
		if(jugadores.get(turnoActual).equals(nombre)) {
			return true;
		}
		return false;
	}
	
	public synchronized void avanzarTurno() {
		if(turnoActual==3) {
			turnoActual = 0;
		}else {
			turnoActual++;
		}
	}
	
	public synchronized void moverFicha(String nombre, int ficha, int movimiento) {
		int[] posicionActual = piezas.get(nombre);
		posicionActual[ficha] = posicionActual[ficha] + movimiento;
	}
	
	public int lanzarDado() {
		Random r = new Random();
		int n = r.nextInt(1,7);
		return n;
	}
	
	public boolean getTerminada(){
		return this.terminada;
	}
	
}
