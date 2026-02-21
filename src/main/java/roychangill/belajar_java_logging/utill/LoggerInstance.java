package roychangill.belajar_java_logging.utill;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggerInstance {

    public  static Logger instance(Class<?> classess){
        return LoggerFactory.getLogger(classess);
    }

}
