package roychangill.belajar_java_logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import java.util.HashMap;
import java.util.Map;

public class LoggingSystem {

    private  static Map<String ,String > profil = new HashMap<>();
    private  static  final Logger log = LoggerFactory.getLogger(LoggingSystem.class);

    public static void main(String[] args) {
        profil.putAll(Map.of(
                "Gilbrant", "Gilbrant123",
                "Roychan", "123"
        ));

        try {
            login("Gilbrant", "Gilbrant123");

        }finally {
            MDC.remove("username");
        }
    }

    public  static void login(String  name, String pass){
        MDC.put("username", name);
        log.debug("Mencoba Login...");

        if (!profil.containsKey(name)){
            log.warn("Attempt login non-existent user");
            return;
        }
            if (!profil.get(name).equals(pass)){
                log.error("Wrong password");
            }else {
                log.info("Login Success");
            }



    }
}
