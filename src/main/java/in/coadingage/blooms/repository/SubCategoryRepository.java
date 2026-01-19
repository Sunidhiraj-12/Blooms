package in.coadingage.blooms.repository;

import in.coadingage.blooms.models.SubCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface SubCategoryRepository extends MongoRepository<SubCategory,String> {

    List<SubCategory> findAllByCategoryIDAndActiveTrue(String categoryid);
}
