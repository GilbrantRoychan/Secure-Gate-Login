package roychangill.belajar_java_logging;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import roychangill.belajar_java_logging.utill.LoggerInstance;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class TestLog {

    private  static  final Logger log = LoggerInstance.instance(TestLog.class);

    @Test
    void testLog() throws InterruptedException {
        log.info("Test log {}", "Filbrant");
    }

    @Test
    void leveLog() {
        // level log sendiri di bagi menjadi beberapa tergantung urgenitas informasi tersebut dan di sesuaikan dengan  jenis erronya
        //
        /*
        *  trace -> yang paling rendah tracing
        * debug ->  informasi debug
        * info
        * warn
        * error
        * */
        log.info("hjasjasjasjajhs");

        Assertions.assertFalse(false);
    }

    @Test
    void logFormat() {
        // kita bs memasukan paramter di masing masing method dengan bantuan overloading methid nya

        // ex menampilkan pesan warning

        // overloading method tanpa parameter
        log.warn("tidak boleh  pembagian 0");

        //overloading method dengan parameter dengan memasukan object, di param 2 dan {}
        log.warn("tidak boleh  pembagian {}", 0);

        // overloading dengan men throw exeptions/Throwable
        log.warn("tidak boleh  pembagian 0", new ArithmeticException());



        // ketika ada 3 parameter, maka parenthies / kurung kurawal harus 3
        log.warn("hasil dari {} di bagi {} adalah {}, nilai 0 tidak boleh", 10,0, (10/0));
    }
}
