package dam.saruman.demo.repository;

import dam.saruman.demo.entity.Enemigo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface EnemigoRepository extends JpaRepository<Enemigo, Long> {

    List<Enemigo> findByNombre(String nombre);

}
