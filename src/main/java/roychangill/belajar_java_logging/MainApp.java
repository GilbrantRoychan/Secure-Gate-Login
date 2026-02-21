package roychangill.belajar_java_logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class MainApp {

    private  static  final Logger log = LoggerFactory.getLogger(MainApp.class);
    private  static List<String > datas = new ArrayList<>();

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Test");
        log.info("test");

    }

      static  void createData(String nama){
        if (datas.add(nama)){
            log.info("Sucess input data");
        }else {
            log.error("gagal input data");
        }
      }

      static  void getAlldata(){
        datas.forEach(System.out::println);
      }

}
