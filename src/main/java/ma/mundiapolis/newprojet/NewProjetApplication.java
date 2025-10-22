package ma.mundiapolis.newprojet;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;
import ma.mundiapolis.newprojet.entities.Product;
import ma.mundiapolis.newprojet.repository.ProductRepository;
import java.util.List;

@SpringBootApplication
public class NewProjetApplication implements CommandLineRunner {
@Autowired
    ProductRepository productRepository;
    public static void main(String[] args) {
        SpringApplication.run(NewProjetApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        List<Product> products = productRepository.findAll();

//        products.forEach( p-> {
//            System.out.println(p.toString());
//        });

//        Product product = productRepository.findById(Long.valueOf(1)).get();
//        System.out.println(product.getId());
//        System.out.println(product.getName());
//        System.out.println(product.getPrice());
//        System.out.println(product.getQuantity());

        List<Product> productListes =  productRepository.findByNameContains("C");
        productListes.forEach( p-> {
            System.out.println(p.getName());
        });

        System.out.println("-----------------------------------------");

        List<Product> productListes2 =  productRepository.search("%C%");
        productListes2.forEach( p-> {
            System.out.println(p.getName());
        });

        System.out.println("--------------------------------------");
        List<Product> productListes3 =  productRepository.findByPriceGreaterThan(3000);
        productListes3.forEach( p-> {
            System.out.println(p.getName());
        });


        List<Product> productListes4 =  productRepository.findByPrice(3000);
        productListes4.forEach( p-> {
            System.out.println(p.getName());
        });
    }
}
