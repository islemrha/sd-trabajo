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
	
	private static final int meta = 7;
	private String ganador = null;
	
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
	
	public synchronized boolean moverFicha(String nombre, int ficha, int movimiento) {
		int[] posicionActual = piezas.get(nombre);
		if (posicionActual[ficha] >= meta) {
			return false;
		}
		posicionActual[ficha] = Math.min(meta, posicionActual[ficha] + movimiento);
		
		boolean haGanado = true;
		for(int pos : posicionActual) {
			if(pos<meta) {
				haGanado=false;
				break;
			}
		}
		
		if(haGanado) {
			finalizarPartida("Ha ganado " + nombre + "!");
		}
		
		return true;
	}
	
	public synchronized void finalizarPartida(String mensaje) {
		if(!terminada) {
			this.terminada = true;
			this.ganador = mensaje;
			
			for(Semaphore sem : semaforos.values()) {
				sem.release();
			}
		}
	}
	
	
	public synchronized boolean getTerminada(){
		return this.terminada;
	}
	
	public int lanzarDado() {
		Random r = new Random();
		int n = r.nextInt(1,7);
		return n;
	}
	
	public synchronized String getGanador() {
		return this.ganador;
	}
	
}
