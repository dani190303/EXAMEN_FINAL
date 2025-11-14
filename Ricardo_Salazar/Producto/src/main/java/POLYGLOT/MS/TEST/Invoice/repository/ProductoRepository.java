package POLYGLOT.MS.TEST.Invoice.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import POLYGLOT.MS.TEST.Invoice.model.ProductoModel;


@Repository
public interface ProductoRepository extends CrudRepository<ProductoModel,Integer> {
   
}



