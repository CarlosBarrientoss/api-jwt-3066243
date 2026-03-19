package co.com.apirest.repository;

import co.com.apirest.entity.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    boolean existsByCodigo(String codigo);
    Page<Producto> findByNombreContainingIgnoreCase(Pageable pageable, String nombre);
}
