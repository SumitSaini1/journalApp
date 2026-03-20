package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.model.JournalEntry;

import net.engineeringdigest.journalApp.service.JournalEntryService;
import net.engineeringdigest.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryService entryService;

    @Autowired
    private UserService userService;


    @GetMapping("/showAll/{userName}")
    public ResponseEntity<List<JournalEntry>> getJornalEntriesByUserName(@PathVariable String userName) {
        List<JournalEntry>all=entryService.getJornalEntriesByUserName(userName);
        if(all!=null && !all.isEmpty()){
            return new ResponseEntity<>(all,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);



    }

    @PostMapping("/add/{userName}")
    public ResponseEntity<String> addJournalEntryByUser(@RequestBody JournalEntry entry, @PathVariable String userName) {


        boolean result = entryService.saveEntry(entry, userName);
        if (result) {
            return new ResponseEntity<>("Journal Entry Created Successfully", HttpStatus.CREATED);

        } else {
            return new ResponseEntity<>("Wrong Input", HttpStatus.BAD_REQUEST);
        }


    }

    @GetMapping("/id/{id}")
    public ResponseEntity<JournalEntry> getById(@PathVariable String id) {

        JournalEntry entry = entryService.getById(id);

        if (entry != null) {
            return new ResponseEntity<>(entry, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/delete/{userName}/{id}")
    public ResponseEntity<String> deleteByID(@PathVariable String id,@PathVariable String userName) {
        boolean response=entryService.deleteById(id,userName);
        if(response){
            return new ResponseEntity<>("Deleted By Id " + id, HttpStatus.OK);

        }
        return new ResponseEntity<>("Not Found",HttpStatus.NOT_FOUND);

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateById(@PathVariable String id, @RequestBody JournalEntry newEntry) {
        entryService.updateByID(id, newEntry);
        return new ResponseEntity<>("Updated Entry with ID: " + id, HttpStatus.OK);

    }


}
