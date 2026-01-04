package asek.shongo.asekshongo.Service;

import java.util.List;
import java.util.Optional;

import asek.shongo.asekshongo.Models.User;

public interface UserService {

    Optional<User> findOne(Long id);
	List<User> findAll();
	void save(User user);
	void update(User user);
	void delete(Long id);
	void delete(User user);
}
