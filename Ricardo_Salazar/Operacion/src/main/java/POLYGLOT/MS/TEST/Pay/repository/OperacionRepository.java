package POLYGLOT.MS.TEST.Pay.repository;
 
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
 
import POLYGLOT.MS.TEST.Pay.model.OperacionModel;
 
@Repository
public interface OperacionRepository extends CrudRepository<OperacionModel, Integer>{
   
}

