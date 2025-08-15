package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.entity.journalEntry;
import net.engineeringdigest.journalApp.entity.user;
import net.engineeringdigest.journalApp.repository.journalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class journalEntryService {

    @Autowired
    private journalEntryRepository journalEntryRepo;
    @Autowired
    private userService userService;

    @Transactional
    public void saveEntry(journalEntry myEntry , String userName){
       try {
           user user = userService.findByUserName(userName);
           myEntry.setDate(LocalDateTime.now());
           journalEntry saved = journalEntryRepo.save(myEntry);
           user.getJournalEntries().add(saved);
           userService.saveEntry(user);
       } catch (Exception e){
           System.out.println(e);
           throw new RuntimeException("An Error occurred while saving the entry", e);
       }
    }
    public void saveEntry(journalEntry myEntry ){
        journalEntryRepo.save(myEntry);
    }

    public List<journalEntry> getAll(){
        return journalEntryRepo.findAll();
    }

    public Optional<journalEntry> findById(ObjectId id){
        return journalEntryRepo.findById(id);
    }

    @Transactional
    public boolean deleteByID(ObjectId id, String userName){
        boolean removed = false;
        try {
            user user = userService.findByUserName(userName);
            removed = user.getJournalEntries().removeIf(x -> x.getId().equals(id));
            if (removed){
                userService.saveEntry(user);
                journalEntryRepo.deleteById(id);
            }
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException("An error occur while deleting an entry", e);
        }
        return removed;
    }
}
