package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.JournalApplication;
import net.engineeringdigest.journalApp.model.JournalEntry;
import net.engineeringdigest.journalApp.model.User;
import net.engineeringdigest.journalApp.repository.JournalRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class JournalEntryService {
    @Autowired
    private JournalRepo journalRepo;
    @Autowired
    private UserService userService;

    public boolean saveEntry(JournalEntry entry,String userName) {
        User user=userService.findByName(userName);
        if(user!=null){
            JournalEntry saved=journalRepo.save(entry);
            user.getEntries().add(saved);
            userService.saveUser(user);
            return true;
        }
        return false;

    }

    public List<JournalEntry> getJornalEntriesByUserName(String userName) {
        if(userName==null || userName.isEmpty()){
            return null;
        }
        User user=userService.findByName(userName);
        List<JournalEntry> all=user.getEntries();

        return all;

    }

    public JournalEntry getById(String id) {
        return journalRepo.findById(id).orElse(null);


    }

    public boolean deleteById(String id,String userName) {
        User user=userService.findByName(userName);
        if(user!=null){

            user.getEntries().removeIf(j->j.getId().equals(id));
            userService.saveUser(user);
            journalRepo.deleteById(id);
            return true;
        }
        return false;


    }

    public void updateByID(String id, JournalEntry newEntry) {
        JournalEntry old = journalRepo.findById(id).orElse(null);
        if (old != null) {
            old.setContent(newEntry.getContent() != null && !newEntry.getContent().equals("") ? newEntry.getContent() : old.getContent());
            old.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().equals("") ? newEntry.getTitle() : old.getTitle());
            journalRepo.save(old);
        }

    }


}
