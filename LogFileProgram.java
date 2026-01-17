import java.util.logging.Logger;

public class LogFileProgram {
    private static Logger log=Logger.getLogger("request");
    public static void main(String[] args) {


        try{
            log.info("Line number"+new Exception().getMessage());

        } catch (Exception e) {
        }
    }
}
