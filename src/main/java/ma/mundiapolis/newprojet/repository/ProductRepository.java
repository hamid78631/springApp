package ma.mundiapolis.newprojet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ma.mundiapolis.newprojet.entities.Product;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {
    List<Product> findByNameContains(String name);

    @Query("select p from Product p where p.name like :x")
    List<Product> search(@Param("x")String name);

    List<Product> findByPriceGreaterThan(double price);

    @Query("select p from Product p where p.price > :x")
    List<Product> findByPrice(@Param("x") double price);
}
