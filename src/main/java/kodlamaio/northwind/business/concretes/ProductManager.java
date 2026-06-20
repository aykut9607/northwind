package kodlamaio.northwind.business.concretes;

import kodlamaio.northwind.business.abstracts.ProductService;
import kodlamaio.northwind.core.utilities.results.DataResult;
import kodlamaio.northwind.core.utilities.results.Result;
import kodlamaio.northwind.core.utilities.results.SuccessDataResult;
import kodlamaio.northwind.core.utilities.results.SuccessResult;
import kodlamaio.northwind.dataAccess.abstracts.ProductDao;
import kodlamaio.northwind.entities.concretes.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductManager implements ProductService {

    private ProductDao productDao;

    @Autowired
    public ProductManager(ProductDao productDao) {
        this.productDao = productDao;
    }

    @Override
    public DataResult<List<Product>> getAll() {
        //burda SuccessDataResult (data,true,message) dondurebilir.biz burda data yerine aslında findAll u cagırarak data yerine veritabanındaki tüm verileri cektiğimiz veriyi gonderiyoruz
        return new SuccessDataResult<List<Product>>(this.productDao.findAll(),"Data Listelendi");
         //jpa repository den fonksiyonu cagırdık .bu hepsini getiriyor.
    }

    @Override
    public Result add(Product product) {
        this.productDao.save(product);//ekleme demek
        return new SuccessResult("Ürün eklendi");
    }

    @Override
    public Result update(Product product) {
        if (product.getId() == 0) { // ürün olustugu anda id si java tarafından 0 yapılır.biz eger ürünü ekliceksek zaten id yi bos bırakırız
            //cunku id yi veritabanın otomatik eklicek.o anda 0 olur yani.0 ise ekleme yapcak.ondan hata vericek.
            //0 değilse zaten ürün var demektir o da verilen değerleri tekrardan eklicek yani guncelleme yapcak
            throw new RuntimeException("Güncelleme için ID bilgisi zorunludur!");
        }
        this.productDao.save(product);
        return new SuccessResult("Ürün güncellendi");
    }

    @Override
    public Result delete(int productId) {
        this.productDao.deleteById(productId);
        return new SuccessResult("Ürün silindi");
    }
}
