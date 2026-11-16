package at.bauapp.bauapp.worker.exception;

public class WorkerNotFoundException extends RuntimeException {

public WorkerNotFoundException(Long id){super("Worker" + id + "not found"); }  //Long id=Bigint in worker database //Super jsut gives this message

}


