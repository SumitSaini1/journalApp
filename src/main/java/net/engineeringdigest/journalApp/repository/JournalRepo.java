package net.engineeringdigest.journalApp.repository;
import net.engineeringdigest.journalApp.model.JournalEntry;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface JournalRepo extends MongoRepository<JournalEntry,String> {

}
