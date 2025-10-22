package com;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class Server {
    private static final int PORT = 5000;
    // Store all persons of the system in memory
    private static List<Person> allPersons = Collections.synchronizedList(new ArrayList<>());
    // Map each client to their added persons
    private static Map<Socket, List<Person>> clientData = new ConcurrentHashMap<>();

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server started on port " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected: " + clientSocket);
                clientData.put(clientSocket, Collections.synchronizedList(new ArrayList<>()));

                new Thread(new ClientHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static class ClientHandler implements Runnable {
        private Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (
                    BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
            ) {
                String input;
                while ((input = in.readLine()) != null) {
                    String[] parts = input.split(" ", 2);
                    String command = parts[0].toUpperCase();

                    switch (command) {
                        case "ADD":
                            String[] data = parts[1].split(",");
                            Person p = new Person(
                                    Integer.parseInt(data[0].trim()),
                                    data[1].trim(),
                                    data[2].trim(),
                                    data[3].trim()
                            );
                            allPersons.add(p);
                            clientData.get(socket).add(p);
                            out.println("Person added: " + p);
                            break;

                        case "GET_ALL":
                            for (Person person : allPersons) {
                                out.println(person);
                            }
                            out.println("END");
                            break;

                        case "GET_MINE":
                            for (Person person : clientData.get(socket)) {
                                out.println(person);
                            }
                            out.println("END");
                            break;

                        default:
                            out.println("Unknown command");
                    }
                }
            } catch (IOException e) {
                System.out.println("Client disconnected: " + socket);
            } finally {
                clientData.remove(socket);
                try {
                    socket.close();
                } catch (IOException ignored) {}
            }
        }
    }
}