package com.luzyvida.paginaempresa;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.security.Principal;
import java.util.Map;

@Controller
public class GaleriaController {

    @Autowired
    private FotoGaleriaRepository fotoGaleriaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private Cloudinary cloudinary;

    @GetMapping("/galeria")
    public String mostrarGaleria(Model model) {
        model.addAttribute("fotos", fotoGaleriaRepository.findAllByOrderByFechaSubidaDesc());
        return "galeria";
    }

    @PostMapping("/galeria")
    public String subirFoto(@RequestParam("archivo") MultipartFile archivo,
                            @RequestParam("comentario") String comentario,
                            Model model,
                            Principal principal) {

        if (archivo.isEmpty()) {
            model.addAttribute("error", "Debes seleccionar una foto para subir.");
            model.addAttribute("fotos", fotoGaleriaRepository.findAllByOrderByFechaSubidaDesc());
            return "galeria";
        }

        try {
            Map resultado = cloudinary.uploader().upload(archivo.getBytes(), ObjectUtils.emptyMap());
            String url = (String) resultado.get("secure_url");

            Usuario usuario = usuarioRepository.findByCorreo(principal.getName())
                    .orElseThrow();

            FotoGaleria foto = new FotoGaleria(url, comentario, usuario);
            fotoGaleriaRepository.save(foto);

        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "Hubo un problema al subir la foto. Intenta de nuevo.");
            model.addAttribute("fotos", fotoGaleriaRepository.findAllByOrderByFechaSubidaDesc());
            return "galeria";
        }

        return "redirect:/galeria";
    }

    @PostMapping("/galeria/{id}/eliminar")
    public String eliminarFoto(@PathVariable Long id) {
        fotoGaleriaRepository.deleteById(id);
        return "redirect:/galeria";
    }
}