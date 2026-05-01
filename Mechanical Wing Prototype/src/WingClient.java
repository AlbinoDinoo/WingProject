import java.io.*;
import java.net.*;

public class WingClient {

    public static void main(String[] args) {

        String serverIP = "127.0.0.1";
        int port = 56699;

        try {

            Socket socket = new Socket(serverIP,port);

            BufferedReader Commandor = new BufferedReader(
                new InputStreamReader(System.in)
            );

            BufferedReader Resiver = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            PrintWriter Giver = new PrintWriter(
                    socket.getOutputStream(),
                    true
            );

            System.out.println("Has Connection To The WingServer");
            System.out.println("There are 3 commands: START, STOP, IDLE");

            String command;

            while ((command = Commandor.readLine()) != null) {

                Giver.println(command);

                String response = Resiver.readLine();
                System.out.println("Server Message: " + response);

            }

            socket.close();

        } catch (IOException e) {
            System.err.println(e);
        }
    }
}
