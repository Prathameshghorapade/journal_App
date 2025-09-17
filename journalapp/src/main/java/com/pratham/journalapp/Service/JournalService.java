package com.pratham.journalapp.Service;

import com.pratham.journalapp.Entity.Journal;
import com.pratham.journalapp.Repo.JournalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class JournalService {

    @Autowired
    private JournalRepository journalRepository;

    public void addEntry(Journal journal){

      journalRepository.save(journal);

    }


    public boolean deleteEntryById(String id){
        journalRepository.deleteById(id);
        return true;
    }

    public List<Journal>getAllEntries(){
       return new ArrayList<>(journalRepository.findAll());
    }

    public Optional<Journal> getEntryById(String id){

       return journalRepository.findById(id);
    }

    public boolean updateEntry(Journal journal,String id){
       Optional<Journal>old =journalRepository.findById(id);

       if (old.isPresent()){
           Journal existing= old.get();

           existing.setTitle(journal.getTitle());
           existing.setDescription(journal.getDescription());

           journalRepository.save(existing);
           return true;

       }else
       {
           return false;
       }
    }


}
