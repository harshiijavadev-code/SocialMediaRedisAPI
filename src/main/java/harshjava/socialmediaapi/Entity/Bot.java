package harshjava.socialmediaapi.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name ="Bots")
public class Bot {
    @Column(nullable = false, unique = true)
    private String name;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name ="personDescription")
    private String persondescription;
}
