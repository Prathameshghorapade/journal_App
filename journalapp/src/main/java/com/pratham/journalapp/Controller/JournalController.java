package com.pratham.journalapp.Controller;
import com.pratham.journalapp.Entity.Journal;
import com.pratham.journalapp.Service.JournalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class JournalController {

    @Autowired
    private JournalService journalService;


    @GetMapping
    public List<Journal> getAllJournals(){
        return journalService.getAllEntries();
    }

    @PutMapping("id/{id}")
    public boolean updateJournals(@RequestBody Journal myEntry, @PathVariable String id){
      return  journalService.updateEntry(myEntry,id);
    }

    @GetMapping("id/{id}")
    public Optional<Journal> getById(@PathVariable String id){
        return journalService.getEntryById(id);
    }

    @DeleteMapping("/id/{id}")
    public boolean deleteEntry(@PathVariable String id){
        journalService.deleteEntryById(id);
        return true;
    }



    @PostMapping
    public boolean addEntry(@RequestBody Journal journal){
        journalService.addEntry(journal);
       return  true;
    }


}
