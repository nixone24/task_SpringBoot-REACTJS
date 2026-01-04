package asek.shongo.asekshongo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import asek.shongo.asekshongo.Models.Task;

public interface TaskRepository extends JpaRepository<Task , Long>{

}
