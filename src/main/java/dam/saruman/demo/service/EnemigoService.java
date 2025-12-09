package dam.saruman.demo.service;

import dam.saruman.demo.entity.Enemigo;
import dam.saruman.demo.repository.EnemigoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EnemigoService {
    @Autowired
    private EnemigoRepository enemigoRepository;

    public List<Enemigo> obtenerEnemigos() {
        List<Enemigo> enemigos = enemigoRepository.findAll();
        if (enemigos.isEmpty()) {
            System.out.println("No enemigos");
        } else {
            System.out.println("Sí hay enemigos");
            enemigos.forEach(enemigo -> System.out.println(enemigo.getNombre()));
        }
        return enemigos;
    }

    public Optional<Enemigo> obtenerEnemigoById(String id) {
        return enemigoRepository.findById(id);
    }

    public Enemigo guardarEnemigo(Enemigo enemigo) {
        return enemigoRepository.save(enemigo);
    }

    public Enemigo actualizarEnemigo(String id, Enemigo enemigoDetalles) {
        Optional<Enemigo> enemigo = enemigoRepository.findById(id);
        if (enemigo.isPresent()) {
            Enemigo enemigoExistente = enemigo.get();
            if (enemigoDetalles.getNombre() != null) {
                enemigoExistente.setNombre(enemigoDetalles.getNombre());
            }
            if (enemigoDetalles.getPais() != null) {
                enemigoExistente.setPais(enemigoDetalles.getPais());
            }
            if (enemigoDetalles.getAfiliacion() != null) {
                enemigoExistente.setAfiliacion(enemigoDetalles.getAfiliacion());
            }
            return enemigoRepository.save(enemigoExistente);
        }
        return null;
    }

    public boolean eliminarEnemigo(String id) {
        if (enemigoRepository.existsById(id)) {
            enemigoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
