package kodlamaio.northwind.api.controllers;

import kodlamaio.northwind.business.abstracts.ProductService;
import kodlamaio.northwind.core.utilities.results.DataResult;
import kodlamaio.northwind.core.utilities.results.Result;
import kodlamaio.northwind.entities.concretes.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductsController {
    //isteği karsılayan yer.

    private ProductService productService;
    @Autowired //her constructor injecte ettiğimizde autowired kullancaz.o mainde kendi halledicek yani new lemeyi kendi yapcak.
    public ProductsController(ProductService productService) {
        this.productService = productService;
    }
    //api business ile iletişim kuruyor.dolasyısıyla o katmanın abstractı yani interface olan sınıfı enjecte ediyoruz.

    @GetMapping("/getAll")//iki tur request vardır .1.si veri isteyen ikincisi veri değiştiren .
    //burda bu fonskyion veri getireceği için getmapping dedik.
    public DataResult<List<Product>>getAll(){
        return this.productService.getAll();
    }//kodlama.io/api/products/getAll calısırsa bu fonksiyon calısacak.

    /* @PostMapping("/add")
    public DataResult add(Product product){
        return new DataResult(null,true,"basarili") ;

    }*/
    @PostMapping("/add")
    public Result add(@RequestBody Product product) {
        //frontend den gelen veriyi (JSON) java koduna dönüştürür.mapping ile de product daki field lara eşleştiriyoruz
        //bu anatosyon olmadan ekleme yapamayız cunku java frontend den gelen entity yi okuyamaz.
       return this.productService.add(product);
    }

    @PostMapping("/update")//PutMapping de olabilirdi
    public Result update(@RequestBody Product product) {
        //frontend den gelen veriyi (JSON) java koduna dönüştürür.mapping ile de product daki field lara eşleştiriyoruz
        //bu anatosyon olmadan ekleme yapamayız cunku java frontend den gelen entity yi okuyamaz.
        return this.productService.update(product);
    }

    @DeleteMapping("/delete")//PostMapping de olabilirdi
    public Result delete(@RequestParam int productId) {
        return this.productService.delete(productId);
    }

}
//kodlama.io/api/products dan bir istek geldiğinde bu sınıf karsılıcak.request mapping bunu yapıyor.
//rest controller da dıs bir kontrol mekanızması diyoruz din dunya için