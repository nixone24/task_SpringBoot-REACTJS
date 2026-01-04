package asek.shongo.asekshongo.Service;

import java.util.List;
import java.util.Optional;

import asek.shongo.asekshongo.Models.Role;

public interface RoleService {

    Optional <Role> findOne(Long id);
	List<Role> findAll();
	void save(Role role);
	void update(Role role);
	void delete(Long id);
	void delete(Role role);
}
