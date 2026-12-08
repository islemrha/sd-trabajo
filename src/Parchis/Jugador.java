package Parchis;

import java.io.*;
import java.net.*;
import java.util.*;

public class Jugador {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try(Socket s = new Socket("localhost", 8888);
			ObjectOutputStream oos = new ObjectOutputStream(s.getOutputStream());
			ObjectInputStream ois = new ObjectInputStream(s.getInputStream())){
			
			System.out.println(ois.readUTF());
			oos.writeUTF(sc.nextLine());
			oos.flush();
			
			System.out.println(ois.readUTF());
			System.out.println(ois.readUTF());
			//Aquí ya ha empezado la partida
			
			//Bucle de turnos
			boolean jugando = true;
			while(jugando) {
				String mensaje = ois.readUTF();
				
				if(mensaje.equals("La partida ha terminado")) {
					System.out.println(mensaje);
					System.out.println(ois.readUTF());
					jugando = false;
				}else {
					System.out.println(mensaje);
					System.out.println(ois.readUTF());
					System.out.println(ois.readUTF());
					System.out.println(ois.readUTF());
					
					
					
					boolean valido = false;
					while(!valido) {
						int ficha = sc.nextInt();
						
						while(ficha<0 || ficha>3) {
							System.out.println("Ficha no válida, introduce un número entre 0 y 3:");
							ficha = sc.nextInt();
						}
						
						oos.writeInt(ficha);
						oos.flush();
						
						String respuesta = ois.readUTF();
						System.out.println(ois.readUTF());
						
						if(respuesta.equals("Movimiento realizado")) {
							valido = true;
						}
					}
					
					
					
					
				}
			}
			
			
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
}
