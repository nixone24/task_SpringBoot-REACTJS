package asek.shongo.asekshongo.Service.Impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import asek.shongo.asekshongo.Models.Role;
import asek.shongo.asekshongo.Repository.RoleRepository;
import asek.shongo.asekshongo.Service.RoleService;

@Service
public class RoleServiceImpl implements RoleService{

    @Autowired
    RoleRepository repository;

    @Override
    public Optional<Role> findOne(Long id) {

        return repository.findById(id);
    }

    @Override
    public List<Role> findAll() {

        return repository.findAll();
    }

    @Override
    public void save(Role role) {

        repository.save(role);
    }

    @Override
    public void update(Role role) {

        repository.save(role);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public void delete(Role role) {
        repository.delete(role);
    }
}
