package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.entity.user;
import net.engineeringdigest.journalApp.repository.userRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class userServiceTests {
    @Autowired
    private userRepository userRepo;


    @ParameterizedTest
    @ValueSource(strings = {
            "Ram",
            "Prateek"
    })
    public void testFindByUserName(String name){
        assertNotNull(userRepo.findByUserName(name));
    }
}
