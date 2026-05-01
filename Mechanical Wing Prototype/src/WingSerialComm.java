import com.fazecast.jSerialComm.SerialPort;
import java.io.*;

public class WingSerialComm {
    private SerialPort port;
    private OutputStream Giver;
    private InputStream Resiver;

    public WingSerialComm(String portname) throws Exception {
        port = SerialPort.getCommPort(portname);
        port.setBaudRate(9600);

        if (!port.openPort()) {
            throw new RuntimeException("Failed to connect thought that port");
        }

        Thread.sleep(2000);

        Giver = port.getOutputStream();
        Resiver = port.getInputStream();
        System.out.println("Im not wating anymore cuz im the best");
        StartListening();
    }

    public void SendCommandToArduino(String command) throws IOException {
        Giver.write((command + "\n").getBytes());
        Giver.flush();
    }


    //This method was made with the help of AI. Its a debug test to be sure the arduino was resiving and giving data
    public void StartListening() {
        new Thread(() -> {
            try {
                Resiver = port.getInputStream();
                byte[] buffer = new byte[1024];
                Thread.sleep(2000);

                while (true) {
                    int available = port.bytesAvailable();

                    if (available > 0) {
                        int len = Resiver.read(buffer);

                        if (len > 0) {
                            String response = new String(buffer, 0, len).trim();
                            System.out.println(response);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    public void close() {
        port.closePort();
    }
}