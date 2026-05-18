package com.ncrnexus;

import com.ncrnexus.model.Usuario;
import com.ncrnexus.repository.UsuarioRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

// Controlador principal encargado
// de manejar las vistas del sistema
@Controller
public class HomeController {

    // Conexión con la base de datos
    // para realizar operaciones de usuarios
    @Autowired
    private UsuarioRepository usuarioRepository;

    // Página principal del sistema
    @GetMapping("/")
    public String inicio() {

        return "index";
    }

    // Mostrar vista de login
    @GetMapping("/login")
    public String login(){

        return "login";
    }

    // Validación del inicio de sesión
    @PostMapping("/validarLogin")
    public String validarLogin(String correo,
                               String password,
                               Model model){

        // Buscar usuario por correo y contraseña
        Usuario usuario =
                usuarioRepository
                .findByCorreoAndPassword(correo, password);

        // Si el usuario existe, ingresar al dashboard
        if(usuario != null){

            model.addAttribute("usuarioLogueado", usuario);

            return "dashboard";
        }

        // Mensaje de error si las credenciales son incorrectas
        model.addAttribute("error",
                "Correo o contraseña incorrectos");

        return "login";
    }

    // Mostrar vista para recuperación de contraseña
    @GetMapping("/recuperar")
    public String recuperar(){

        return "recuperar";
    }

    // Actualizar contraseña del usuario
    @PostMapping("/actualizarPassword")
    public String actualizarPassword(String correo,
                                     String password){

        // Buscar usuario por correo
        Usuario usuario =
                usuarioRepository.findByCorreo(correo);

        // Si el usuario existe, actualizar contraseña
        if(usuario != null){

            usuario.setPassword(password);

            usuarioRepository.save(usuario);
        }

        return "redirect:/login";
    }

    // Mostrar formulario de registro
    @GetMapping("/registro")
    public String registro(Model model){

        model.addAttribute("usuario", new Usuario());

        return "registro";
    }

    // Guardar nuevo usuario
    @PostMapping("/guardarUsuario")
    public String guardarUsuario(Usuario usuario){

        String prefijo = "";

        // Asignar prefijo según el área
        if(usuario.getArea().equals("Soporte técnico")){
            prefijo = "SET";
        }

        else if(usuario.getArea().equals("Ventas")){
            prefijo = "VEN";
        }

        else if(usuario.getArea().equals("Atención al cliente")){
            prefijo = "ATC";
        }

        // Obtener cantidad de usuarios por área
        List<Usuario> usuariosArea =
                usuarioRepository.findByArea(usuario.getArea());

        int numero = usuariosArea.size() + 1;

        // Generar código automático
        String codigo = prefijo + "-" +
                String.format("%03d", numero);

        usuario.setCodigo(codigo);

        // Guardar usuario en la base de datos
        usuarioRepository.save(usuario);

        return "redirect:/registro";
    }

}