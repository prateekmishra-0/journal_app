package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.user;
import net.engineeringdigest.journalApp.service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private userService userService;

    @GetMapping("/health-check")
    public String healthCheck(){
        return "OK";
    }

    @PostMapping("/create-user")
    public void createUser(@RequestBody user newUser){
        userService.saveNewEntry(newUser);
    }
}
