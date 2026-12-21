package at.bauapp.bauapp.worker.controller;

import at.bauapp.bauapp.worker.dto.CreateWorkerDto;
import at.bauapp.bauapp.worker.dto.UpdateWorkerDto;
import at.bauapp.bauapp.worker.model.Worker;
import at.bauapp.bauapp.worker.service.WorkerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // This class answers web requests. Return values are sent back as JSON.
@RequestMapping("/worker")
public class WorkerController {

    private final WorkerService workerService; //final- once when Spring creates the controller, then it can never be swapped or set to null by accident
//private-only the controller itself uses it

    public WorkerController(WorkerService workerService) {
        this.workerService=workerService;
    }


    @GetMapping // says, this method answers GET requests to the base address
    public List<Worker> getAll(){return workerService.findAll();}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Worker create(@Valid@RequestBody CreateWorkerDto dto)
    {
        return workerService.create(dto);

    }

    @GetMapping("/{id}")
    public Worker getById(@PathVariable Long id) //Take id from the address

    { return workerService.findById(id); }

    @PutMapping("/{id}")
    public Worker update(@PathVariable Long id , @Valid @RequestBody UpdateWorkerDto dto) // Pathvariable asht per path variable
    {
        return workerService.update(id,dto);

    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete (@PathVariable Long id)
    {
       workerService.delete(id);

    }


}

