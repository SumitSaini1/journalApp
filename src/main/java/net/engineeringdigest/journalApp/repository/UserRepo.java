package net.engineeringdigest.journalApp.repository;


import net.engineeringdigest.journalApp.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepo extends MongoRepository<User,String> {
    User findByUserName(String userName);
}
