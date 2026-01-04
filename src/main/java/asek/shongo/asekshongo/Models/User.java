package asek.shongo.asekshongo.Models;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Table(name = "Utilisateurs")
@Data
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private long id;
    private String nom;
    private String prenom;
    private String email;
    private Date birthDate;
    private boolean active;
    private String password;
    @ManyToOne
    private Role role;
    
}
