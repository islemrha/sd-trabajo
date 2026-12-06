package Parchis;

import java.io.*;
import java.net.*;
import java.util.concurrent.*;

public class Servidor {
	public static void main(String[] args) {
		ExecutorService pool = Executors.newCachedThreadPool();
		try(ServerSocket ss = new ServerSocket(8888)){
			while(true) {
				final CyclicBarrier barrera = new CyclicBarrier(4);
				Partida partida = new Partida();
				try {
					for(int i=0; i<4; i++) {
						Socket s = ss.accept();
						pool.execute(new AtenderPeticion(s, partida, barrera));
					}
				}catch(IOException e) {
					e.printStackTrace();
				}
			}
		}catch(IOException e) {
			e.printStackTrace();
		}finally {
			pool.shutdown();
		}
	}
}
