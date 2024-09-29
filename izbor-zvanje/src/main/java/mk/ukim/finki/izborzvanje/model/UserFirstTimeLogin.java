package mk.ukim.finki.izborzvanje.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class UserFirstTimeLogin {
    @Id
    String username;

    boolean firstTimeLogin;

    public UserFirstTimeLogin(String username, boolean firstTimeLogin) {
        this.username = username;
        this.firstTimeLogin = firstTimeLogin;
    }
}
