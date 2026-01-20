import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class UserClassHiber {

    @Id
    // Agar manually id dena chahte ho to @GeneratedValue hata do
    // @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;

    public UserClassHiber() {
    }

    public UserClassHiber(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
