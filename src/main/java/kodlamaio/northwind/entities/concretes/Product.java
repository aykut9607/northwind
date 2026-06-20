package kodlamaio.northwind.entities.concretes;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name="products")
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id//primary key belirtiyoruz
    @GeneratedValue(strategy = GenerationType.IDENTITY) //id alanının) otomatik olarak nasıl üretileceğini belirten anotasyondur.Bu Olmazsa Ne Olur?
    //Eğer bu anotasyonu kullanmazsan, veri tabanına yeni bir ürün (Product) veya yeni bir kullanıcı eklemek istediğinde,
    //Java senden o ürünün ID'sini de elle girmeni (manuel olarak atamanı) bekler.
    @Column(name="product_id")
    private int id;

    @Column(name="category_id")
    private int categoryId;

    @Column(name="product_name")
    private String productName;

    @Column(name="unit_price")
    private double unitPrice;

    @Column(name="units_in_stock")
    private short unitsInStock;

    @Column(name="quantity_per_unit")
    private String quantityPerUnit;
    
}
