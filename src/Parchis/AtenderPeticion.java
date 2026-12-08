package Parchis;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class AtenderPeticion implements Runnable{
	private Socket s;
	private Partida partida;
	private CyclicBarrier barrera;
	
	public AtenderPeticion(Socket s, Partida partida, CyclicBarrier barrera){
		this.s = s;
		this.partida = partida;
		this.barrera = barrera;
		
	}
	
	public void run() {
		try(ObjectOutputStream oos = new ObjectOutputStream(s.getOutputStream());
			ObjectInputStream ois = new ObjectInputStream(s.getInputStream())){
			
			oos.writeUTF("Introduce tu nombre:");
			oos.flush();
			String nombre = ois.readUTF();
			partida.addJugador(nombre);

			oos.writeUTF("Esperando a que se conecten todos los jugadores...");
			oos.flush();
			
			barrera.await();

			
			oos.writeUTF("Partida iniciada");
			oos.flush();
			
			while(!partida.getTerminada()) {
				//espera al turno con el semaforo que he creado en partida
				partida.esperarTurno(nombre);
				
				//vuelvo a comprobarlo por si se ha acabado la partida durante la espera
				if (partida.getTerminada()) {
					break;
				}
				
				int dado = partida.lanzarDado();
				oos.writeUTF("TU TURNO");
				oos.writeUTF("Has sacado un " + dado);
				oos.writeUTF("Tus fichas estan en las posiciones " + partida.getPosiciones(nombre));
				oos.writeUTF("Qué ficha quieres mover? (0-3)");
				oos.flush();
				
				int ficha = ois.readInt();
				
				while (!partida.moverFicha(nombre, ficha, dado)) {
					oos.writeUTF("Ficha no valida");
					oos.writeUTF("Esa ficha ya está en la meta. Elige otra (0-3):");
					oos.flush();
					ficha = ois.readInt();
				}
				
				oos.writeUTF("Movimiento realizado");
				oos.writeUTF("Posiciones actualizadas: " + partida.getPosiciones(nombre));
				oos.flush();
				
				if (!partida.getTerminada()) {
				    partida.avanzarTurno();
				}
				
			}
			
			oos.writeUTF("La partida ha terminado");
			oos.writeUTF(partida.getGanador());
			oos.flush();
			
			
		}catch(IOException | InterruptedException | BrokenBarrierException e) {
			e.printStackTrace();
		}finally {
			try {
				s.close();
			}catch(IOException e) {
				e.printStackTrace();
			}
		}
	}
}
