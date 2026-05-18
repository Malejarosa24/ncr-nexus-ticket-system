package com.ncrnexus.repository;

import com.ncrnexus.model.Usuario;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    List<Usuario> findByArea(String area);

    Usuario findByCorreoAndPassword(String correo, String password);

    Usuario findByCorreo(String correo);

}