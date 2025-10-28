package br.com.senac.api.repositorios;

import br.com.senac.api.modelos.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarcaRepositorio  extends JpaRepository<Marca, Long> {
}
