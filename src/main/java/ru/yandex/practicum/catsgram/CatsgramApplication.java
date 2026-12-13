package ru.yandex.practicum.catsgram;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import ru.yandex.practicum.catsgram.repository.Mainrepository;

import java.sql.SQLException;

//@SpringBootApplication
public class CatsgramApplication {
    public static void main(String[] args) {
        Mainrepository mainrepository = new Mainrepository();
        try {
            mainrepository.createTable();
            mainrepository.insertData();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        //SpringApplication.run(CatsgramApplication.class, args);
    }
}
