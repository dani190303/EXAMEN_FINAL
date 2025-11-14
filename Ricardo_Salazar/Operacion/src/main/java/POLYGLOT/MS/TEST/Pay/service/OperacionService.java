package POLYGLOT.MS.TEST.Pay.service;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import POLYGLOT.MS.TEST.Pay.model.OperacionModel;
import POLYGLOT.MS.TEST.Pay.repository.OperacionRepository;
 
import jakarta.transaction.Transactional;
 
@Service
public class OperacionService  implements IOperacionService {
 
    @Autowired
    private OperacionRepository payRepositoy;
 
    @Override
    @Transactional
    public OperacionModel add(OperacionModel payModel) {
        return payRepositoy.save(payModel);
    }
    
   
}
