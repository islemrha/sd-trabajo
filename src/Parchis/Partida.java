package Parchis;

import java.util.*;
import java.util.concurrent.*;

public class Partida {
	private ArrayList<String> jugadores = new ArrayList<>();
	private int turnoActual =  0;
	private boolean terminada = false;
	private HashMap<String, int[]> piezas = new HashMap<String, int[]>();
	//Voy a usar semaforos para gestionar los turnos
	private HashMap<String, Semaphore> semaforos = new HashMap<>();
	
	public synchronized void addJugador(String nombre) {
		if(jugadores.isEmpty()) {
			semaforos.put(nombre, new Semaphore(1));
		}else {
			semaforos.put(nombre, new Semaphore(0));
		}
		jugadores.add(nombre);
		piezas.put(nombre, new int[]{0,0,0,0});
	}
	
	public void esperarTurno(String nombre) {
		try {
			semaforos.get(nombre).acquire();
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	public synchronized String getPosiciones(String nombre) {
		return Arrays.toString(piezas.get(nombre));
	}

	public synchronized void avanzarTurno() {
		if(turnoActual==3) {
			turnoActual = 0;
		}else {
			turnoActual++;
		}
		String siguiente = jugadores.get(turnoActual);
		semaforos.get(siguiente).release();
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
	
	public synchronized boolean getTerminada(){
		return this.terminada;
	}
	
}
