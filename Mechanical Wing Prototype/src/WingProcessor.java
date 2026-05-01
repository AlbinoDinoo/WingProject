public class WingProcessor {

    private WingController WingController;

    public WingProcessor(WingController WingController) {
        this.WingController = WingController;
    }


    public String Process(WingCommand command) {
        String CommandMessage = command.getCommand();

        switch (CommandMessage.toUpperCase()) {
            case "START":
                WingController.Start();
                return "Starting Wing Simulation";


            case "STOP":
                WingController.Stop();
                return "Stopping Wing Simulation";


            case "IDLE":
                WingController.Idle();
                return "Making Wings Work";


            default:
                WingController.Other();
                return "FOLLOW THE INSTUCTIONS.....dingus";
        }
    }
}
