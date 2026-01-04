package asek.shongo.asekshongo.Service;

import java.util.List;
import java.util.Optional;

import asek.shongo.asekshongo.Models.State;

public interface StateService {

    Optional<State> findOne(Long id);
	List<State> findAll();
	void save(State state);
	void update(State state);
	void delete(Long id);
	void delete(State state);
}
