public class WingController {

    private WingSerialComm Arduino;

    public WingController(WingSerialComm Arduino){
        this.Arduino = Arduino;
    }

    public void Start(){
        System.out.println("Starting Wing Simulation");
        try {
            Arduino.SendCommandToArduino("START");
        }
        catch (Exception e){
            System.out.println("Error when sending START to arduino");
        }
    }
    public void Stop(){
        System.out.println("Stopping Wing Simulation");
        try {
            Arduino.SendCommandToArduino("STOP");
        }
        catch (Exception e){
            System.out.println("Error when sending STOP to arduino");
        }
    }
    public void Idle(){
        System.out.println("Making Wings Work");
        try {
            Arduino.SendCommandToArduino("IDLE");
        }
        catch (Exception e){
            System.out.println("Error when sending IDLE to arduino");
        }
    }
    public void Other(){
        System.out.println("Unknown Command");
    }
}
