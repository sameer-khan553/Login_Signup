package Login_Create.repo;

import Login_Create.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface userRepo extends JpaRepository<User, Integer> {

    // is user exist or not
        boolean existsByEmail(String email);

        // for login purpose
        User findByEmail(String email);
}
