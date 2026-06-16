package dev.lgcirilo.simplerestapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import static dev.lgcirilo.simplerestapi.util.MyParallelStream.runNonParallelStream;
import static dev.lgcirilo.simplerestapi.util.MyParallelStream.runParallelStream;

@SpringBootApplication
public class SimplerestapiApplication {

    public static void main(String[] args) {
        runNonParallelStream();
        runParallelStream();
        SpringApplication.run(SimplerestapiApplication.class, args);
    }
}
