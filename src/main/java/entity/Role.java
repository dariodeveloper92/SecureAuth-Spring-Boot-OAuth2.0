package entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "roles")
@NoArgsConstructor
@AllArgsConstructor
@Data // Lombok: genera getter, setter, equals, hashCode, toString
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable=false, unique=true)
    private String name; // es. ROLE_USER, ROLE_ADMIN

    public Role(Object o, String roleUser) {
    }

    // Costruttore con solo il nome (per creare nuovi ruoli)
    public Role(String name) {
        this.name = name;
    }
}