package at.bauapp.bauapp.worker.service;

import at.bauapp.bauapp.project.exception.ProjectNotFoundException;
import at.bauapp.bauapp.worker.dto.CreateWorkerDto;
import at.bauapp.bauapp.worker.dto.UpdateWorkerDto;
import at.bauapp.bauapp.worker.exception.WorkerNotFoundException;
import at.bauapp.bauapp.worker.model.Worker;
import at.bauapp.bauapp.worker.repo.WorkerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

//Bean is Spring word for "An object it manages"
@Service //Sticker tells Spring"This class is a service "Create 1 object of it and manage it for me"
public class WorkerService {

    private final WorkerRepository workerRepository; //this is an interface cant build objects from it
//No real methods in it

    //const of service// service says what it needs
    public WorkerService(WorkerRepository workerRepository) {
        this.workerRepository = workerRepository;
    }

    public List<Worker> findAll() {
        return workerRepository.findAll();
    }


    public Worker create(CreateWorkerDto request) {

        Worker worker = new Worker(
                request.firstName(),
                request.lastName(),
                request.role(),
                request.hourlyRate()


        );
        return workerRepository.save(worker);
    }

    public Worker findById(Long id) {
        return workerRepository.findById(id).orElseThrow(() -> new WorkerNotFoundException(id));
    }

    public Worker update(Long id, UpdateWorkerDto dto) {
        Worker worker = findById(id);
            worker.update(
                    dto.firstName(),
                    dto.lastName(),
                    dto.role(),
                    dto.hourlyRate()
            );

            return workerRepository.save(worker);
        }


        public void delete (Long id)
        {
            Worker worker = findById(id);
            workerRepository.delete(worker);
        }


    }
