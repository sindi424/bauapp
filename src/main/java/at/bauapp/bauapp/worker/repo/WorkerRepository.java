package at.bauapp.bauapp.worker.repo;

import at.bauapp.bauapp.worker.model.Worker;
import org.springframework.data.jpa.repository.JpaRepository;


//Interface//Talks to the database//even thou empty//Uses all methods save,findAill, findbyid etc
//Spring and Hibernate turn these into =Insert,Select etc
public interface WorkerRepository extends JpaRepository<Worker,Long>{
    //This repository is the archive for Worker objects, with Long id


}
