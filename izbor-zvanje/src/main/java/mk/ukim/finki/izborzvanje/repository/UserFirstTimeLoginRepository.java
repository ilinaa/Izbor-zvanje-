package mk.ukim.finki.izborzvanje.repository;

import mk.ukim.finki.izborzvanje.model.UserFirstTimeLogin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserFirstTimeLoginRepository extends JpaRepository<UserFirstTimeLogin,String> {
    UserFirstTimeLogin getUserFirstTimeLoginByUsername(String username);
}
