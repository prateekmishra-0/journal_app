package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.entity.user;
import net.engineeringdigest.journalApp.repository.userRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class userService {

    @Autowired
    private userRepository userRepo;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public void saveNewEntry(user myUser){
        myUser.setPassword(passwordEncoder.encode(myUser.getPassword()));
        myUser.setRoles(Arrays.asList("USER"));
        userRepo.save(myUser);
    }
    public void saveAdmin(user myUser){
        myUser.setPassword(passwordEncoder.encode(myUser.getPassword()));
        myUser.setRoles(Arrays.asList("USER", "ADMIN"));
        userRepo.save(myUser);
    }

    public void saveEntry(user myUser){
        userRepo.save(myUser);
    }



    public List<user> getAll(){
        return userRepo.findAll();
    }

    public Optional<user> findById(ObjectId id){
        return userRepo.findById(id);
    }

    public void deleteByID(ObjectId id){
        userRepo.deleteById(id);
    }

    public user findByUserName( String userName){
        return userRepo.findByUserName(userName);
    }
}
