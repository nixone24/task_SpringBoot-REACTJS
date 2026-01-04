package asek.shongo.asekshongo.Service.Impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import asek.shongo.asekshongo.Models.State;
import asek.shongo.asekshongo.Repository.StateRepository;
import asek.shongo.asekshongo.Service.StateService;
@Service
public class StateServiceImpl implements StateService{

    @Autowired
    StateRepository repository;
    
    @Override
    public Optional<State> findOne(Long id) {

        return repository.findById(id);
    }

    @Override
    public List<State> findAll() {
        return repository.findAll();
    }

    @Override
    public void save(State state) {
        repository.save(state);
    }

    @Override
    public void update(State state) {
        repository.save(state);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public void delete(State state) {

        repository.delete(state);
    }

}
