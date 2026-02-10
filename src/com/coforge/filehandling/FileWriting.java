package com.coforge.filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriting {

	public static void main(String[] args) {
		try {
			FileWriter myWriter = new FileWriter("C:\\Files In Java\\Example.txt");
			
			myWriter.write("Welcome to Coforge!");
			myWriter.close();
			System.out.println("Successfully wrote to the file");
		} catch(IOException e) {
			System.out.println("An error occurred.");
			e.printStackTrace();
		}

	}

}
