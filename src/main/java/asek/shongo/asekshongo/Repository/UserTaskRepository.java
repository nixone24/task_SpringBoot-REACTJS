package asek.shongo.asekshongo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import asek.shongo.asekshongo.Models.UserTask;

public interface UserTaskRepository extends JpaRepository<UserTask, Long> {

}
