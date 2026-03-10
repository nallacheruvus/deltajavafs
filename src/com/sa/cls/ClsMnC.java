package com.sa.cls;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.file.Files;
import java.util.Arrays;

import javax.swing.text.Position;

public class ClsMnC {

	public static void main(String[] args) throws UnknownHostException {
		var rec=new Coordinates(21, 32);
		print(rec);
		printa19(rec);
		printb(rec);
		printb20(rec);
		
	}
	
	
	private static void print(Object object) {
		if(object instanceof Coordinates coords) {
			System.out.println("X coordinate is "+coords.x()+" Y coordinate is "+coords.y());
		}
	}
	
	private static void printa19(Object object) {
		if(object instanceof Coordinates(int x,int y)) {
			System.out.println("X coordinate is "+x+" Y coordinate is "+y);
		}
	}
	
	private static void printb(Object object) {
		switch(object) {
		case Coordinates coords: System.out.println("X coordinate is "+coords.x()+" Y coordinate is "+coords.y());
		default:
			break;
		}
	}
	
	private static void printb20(Object object) {
		switch(object) {
		case Coordinates(int x,int y): System.out.println("X coordinate is "+x+" Y coordinate is "+y);
		default:
			break;
		}
	}
	
	

	public static void methDd() throws UnknownHostException {
		InetAddress a[]=InetAddress.getAllByName("www.google.com");
		System.out.println("Addresses: "+Arrays.toString(a));
		//try with resources
		//Thread.stop();
	}
	
	/**
	 * Now write to a text file
	 * {@snippet:
	 * 
	 * try {
			BufferedWriter bw=new BufferedWriter(new FileWriter(new File(path)));
		} catch (IOException e) {
			e.printStackTrace();
		}
	 * 
	 * }
	 * @param path
	 */
	public static void methCa(String path) {
		try {
			BufferedWriter bw=new BufferedWriter(new FileWriter(new File(path)));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
