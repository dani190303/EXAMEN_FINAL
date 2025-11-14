package POLYGLOT.MS.TEST.Invoice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import POLYGLOT.MS.TEST.Invoice.model.ProductoModel;
import POLYGLOT.MS.TEST.Invoice.repository.ProductoRepository;
 
import jakarta.transaction.Transactional;
 
@Service
public class ProductoService implements IProductoService {
 
    @Autowired
    ProductoRepository invoiceRepository;
 
    @Override
    public List<ProductoModel> findAll() {
        return  (List<ProductoModel>)invoiceRepository.findAll();
    }
 
    @Override
    @Transactional
    public ProductoModel update(ProductoModel accountModel) {
        return invoiceRepository.save(accountModel);
    }
 
    @Override
    public ProductoModel findById(Integer id) {
        return invoiceRepository.findById(id).orElse(null);
    }
   
}



