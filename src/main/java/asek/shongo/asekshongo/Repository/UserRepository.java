package asek.shongo.asekshongo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import asek.shongo.asekshongo.Models.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
