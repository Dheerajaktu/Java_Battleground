package server;

import java.io.*;
import java.net.*;

public class MiniTomcatServer {

    public static void main(String[] args) {
        int PORT = 9001;

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println(":: Mini Tomcat started on port " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                handleRequest(clientSocket);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private static void handleRequest(Socket socket) {

        try (
                BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)) {

            String requestLine = reader.readLine();

            System.out.println("Request: " + requestLine);

            // Read remaining HTTP headers
            String line;

            while ((line = reader.readLine()) != null
                    && !line.isEmpty()) {
                System.out.println(line);
            }

            String responseBody;

            if (requestLine != null && requestLine.contains("/hello")) {
                responseBody = "Hello! Welcome to Mini Tomcat.";
            } else {
                responseBody = "404 - Page Not Found";
            }

            int statusCode = responseBody.startsWith("404")
                    ? 404
                    : 200;

            String status = statusCode == 200
                    ? "OK"
                    : "Not Found";

            writer.println("HTTP/1.1 " + statusCode + " " + status);
            writer.println("Content-Type: text/plain; charset=UTF-8");
            writer.println("Content-Length: "
                    + responseBody.getBytes("UTF-8").length);
            writer.println("Connection: close");
            writer.println();

            writer.print(responseBody);
            writer.flush();

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
