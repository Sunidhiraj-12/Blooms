package in.coadingage.blooms.repository;

import in.coadingage.blooms.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface CategoryRepository extends MongoRepository<Category,String> {

    List<Category> findByActiveTrue();
}
