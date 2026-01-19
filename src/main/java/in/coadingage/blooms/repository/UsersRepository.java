package in.coadingage.blooms.repository;

import in.coadingage.blooms.models.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsersRepository extends MongoRepository<Users,String> {
    Optional<Users> findByEmailAndPassword(String email, String password);
}