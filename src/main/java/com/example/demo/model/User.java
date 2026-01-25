import com.example.demo.model.Booking;
import com.example.demo.model.Vehicle;
import lombok.*;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role; // USER, ADMIN

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    /*
    I added this relationship in the User table because it is easier to filter out using just the User repository.
    */

    @OneToMany(mappedBy = "owner")
    private List<Vehicle> vehicles;

    @OneToMany(mappedBy = "user")
    private List<Booking> bookings;

    public enum Role {
        USER, ADMIN
    }
}


