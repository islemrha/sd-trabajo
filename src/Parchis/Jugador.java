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
			
			
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
}
