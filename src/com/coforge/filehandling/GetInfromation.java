package com.coforge.filehandling;

import java.io.File;

public class GetInfromation {

	public static void main(String[] args) {
		File myObj = new File("C:\\Files In Java\\Example.txt");
		if(myObj.exists()) {
			System.out.println("File name: " + myObj.getName());
			System.out.println("Absolute path " + myObj.getAbsolutePath());
			System.out.println("Writeable: " + myObj.canWrite());
			System.out.println("Readble: " + myObj.canRead());
			System.out.println("File size in bytes: " + myObj.length());
		} else {
			System.out.println("The file does not exist.");
		}

	}

}
