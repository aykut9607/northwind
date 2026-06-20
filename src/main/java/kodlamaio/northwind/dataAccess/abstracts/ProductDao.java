package kodlamaio.northwind.dataAccess.abstracts;

import kodlamaio.northwind.entities.concretes.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductDao extends JpaRepository<Product,Integer> {
    //entity yi ve primary key olan satırın değişken sınıfını veriyoruz sorguyu ona gore hazırlıyor .yani Integer ı yazıyoruz.
    //crud operasyonu,getbyid gibi operasyonlar hazır artık.JpaRepository bize bunu sağlıyor.
}
