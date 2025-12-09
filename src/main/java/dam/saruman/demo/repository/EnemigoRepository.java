package dam.saruman.demo.repository;

import dam.saruman.demo.entity.Enemigo;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnemigoRepository extends MongoRepository<Enemigo, String> {

}
