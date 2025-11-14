package POLYGLOT.MS.TEST.Invoice.service;
 
import java.util.List;
 
import POLYGLOT.MS.TEST.Invoice.model.ProductoModel;
 
public interface IProductoService {
   
    public List<ProductoModel> findAll();
    public ProductoModel findById (Integer id);
    public ProductoModel update(ProductoModel invoiceModel);
    

}



