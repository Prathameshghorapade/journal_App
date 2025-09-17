package com.pratham.journalapp.Repo;

import com.pratham.journalapp.Entity.Journal;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalRepository extends MongoRepository<Journal,String> {
}
