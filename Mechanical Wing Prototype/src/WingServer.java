import java.io.*;
import java.net.*;

public class WingServer {

    public static void main(String[] args) {
        int port = 56699;

        try {
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Im waiting for the connection");

            Socket socket = serverSocket.accept();
            System.out.println("Im not wating anymore cuz im the best");


            System.out.println("Connection To Arduino");
            WingSerialComm arduino = new WingSerialComm("COM3");
            System.out.println("Connection Working");

            WingController controller = new WingController(arduino);
            WingProcessor wingProcessor = new WingProcessor(controller);

            System.out.println("Is lissinging now");

            String Message;

            BufferedReader Resiver = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            PrintWriter Giver = new PrintWriter(
                    socket.getOutputStream(),
                    true
            );



            while ((Message = Resiver.readLine()) != null) {

                System.out.println("Resived from client: " + Message);

                WingCommand command = new WingCommand(Message);

                String responce = wingProcessor.Process(command);

                Giver.println(responce);
            }

            //Closing the connection
            arduino.close();
            socket.close();
            serverSocket.close();
        } catch (Exception e) {
            System.err.println(e);
        }
    }
}