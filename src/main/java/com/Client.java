package com;

import java.io.*;
import java.net.*;

public class Client {
    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 5000;

    public static void main(String[] args) {
        try (
                Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                BufferedReader console = new BufferedReader(new InputStreamReader(System.in))
        ) {
            System.out.println("Connected to server. Commands: ADD id,name,userType,address | GET_ALL | GET_MINE");

            String userInput;
            while ((userInput = console.readLine()) != null) {
                out.println(userInput);

                String response;
                while (!(response = in.readLine()).equals("END") && !response.startsWith("Person added")) {
                    System.out.println(response);
                    if (response.startsWith("Person added")) break;
                }
                if (response.startsWith("Person added")) {
                    System.out.println(response);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
