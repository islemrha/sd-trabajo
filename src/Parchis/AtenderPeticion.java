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
			
			oos.writeUTF("Introduce tu nombre");
			oos.flush();
			String nombre = ois.readUTF();
			partida.addJugador(nombre);

			oos.writeUTF("Esperando a que se conecten todos los jugadores...");
			oos.flush();
			
			barrera.await();

			
			oos.writeUTF("Partida iniciada");
			oos.flush();
			
			while(!partida.getTerminada()) {
				
			}
			
			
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
