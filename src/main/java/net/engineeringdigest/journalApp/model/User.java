package net.engineeringdigest.journalApp.model;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import java.util.ArrayList;
import java.util.List;

@Document(collection="user")
@Data
public class User {
    @Id
    private String id;
    @Indexed(unique=true)
    private String userName;

    private String password;

    @DBRef
    private List<JournalEntry> entries=new ArrayList<>();




}
