package com.luzyvida.paginaempresa;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EmpresaController {

    @Autowired
    private EmpresaRepository empresaRepository;

    @Autowired
    private MiembroRepository miembroRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TestimonioRepository testimonioRepository;

    @PostConstruct
    public void inicializarDatos() {
        if (empresaRepository.count() == 0) {
            ArrayList<String> servicios = new ArrayList<>();
            servicios.add("Actividades de lunes a domingo — horarios disponibles en nuestras redes sociales");

            Empresa miEmpresa = new Empresa(
                    "Iglesia Luz y Vida - Una Familia de Conquista",
                    1973,
                    true,
                    "Barrio Colombia, Calle 23 de Enero, Avenida Fuerzas Armadas",
                    servicios,
                    "",
                    "LuzyVida@gmail.com"
            );
            empresaRepository.save(miEmpresa);
        }
    }

    @GetMapping("/")
    public String mostrarInicio(Model model) {
        List<Empresa> empresas = empresaRepository.findAll();
        Empresa miEmpresa = empresas.get(0);

        model.addAttribute("empresa", miEmpresa);
        model.addAttribute("mensajeContacto", new MensajeContacto());
        return "inicio";
    }

    @GetMapping("/empleados")
    public String mostrarEmpleados(@RequestParam(required = false) String buscar, Model model) {
        List<Miembro> miembros;

        if (buscar != null && !buscar.isBlank()) {
            miembros = miembroRepository.findByNombreContainingIgnoreCase(buscar);
        } else {
            miembros = miembroRepository.findAll();
        }

        model.addAttribute("miembros", miembros);
        model.addAttribute("nuevoMiembro", new Miembro());
        model.addAttribute("buscar", buscar);
        return "empleados";
    }

    @GetMapping("/admin")
    public String mostrarPanelAdmin(Model model) {
        model.addAttribute("totalEmpleados", miembroRepository.count());
        model.addAttribute("totalUsuarios", usuarioRepository.count());
        model.addAttribute("totalTestimonios", testimonioRepository.count());
        return "admin";
    }

    @GetMapping("/empleados/{id}")
    public String mostrarDetalleEmpleado(@PathVariable Long id, Model model) {
        Miembro miembro = miembroRepository.findById(id)
                .orElseThrow();
        model.addAttribute("miembro", miembro);
        return "detalle-empleado";
    }



    @PostMapping("/contacto")
    public String recibirContacto(@Valid @ModelAttribute("mensajeContacto") MensajeContacto mensajeContacto,
                                  BindingResult result,
                                  Model model) {
        if (result.hasErrors()) {
            List<Empresa> empresas = empresaRepository.findAll();
            model.addAttribute("empresa", empresas.get(0));
            return "inicio";
        }

        System.out.println("Nuevo mensaje de: " + mensajeContacto.getNombre());
        System.out.println("Correo: " + mensajeContacto.getCorreo());
        System.out.println("Mensaje: " + mensajeContacto.getMensaje());

        model.addAttribute("nombre", mensajeContacto.getNombre());
        return "gracias";
    }

    @PostMapping("/miembros")
    public String agregarMiembro(@ModelAttribute Miembro nuevoMiembro) {
        miembroRepository.save(nuevoMiembro);
        return "redirect:/empleados";
    }

    @GetMapping("/servicios")
    public String mostrarServicios(Model model) {
        List<serviciodetalles> detalles = new ArrayList<>();
        detalles.add(new serviciodetalles("Vigilias semanales",
                "Nos reunimos para velar en oración, buscando la presencia de Dios y renovando nuestras fuerzas espirituales como congregación.",
                "fa-solid fa-moon", "vigilia.jpg"));
        detalles.add(new serviciodetalles("Cadenas de ayuno",
                "Como familia de fe, nos unimos en tiempos de ayuno para consagrarnos y buscar la dirección de Dios sobre nuestras vidas y nuestra iglesia.",
                "fa-solid fa-hands-praying", "ayuno.jpg"));
        detalles.add(new serviciodetalles("Red de oración",
                "Un equipo comprometido a interceder por las peticiones de la congregación, sosteniendo en oración a cada familia y cada necesidad.",
                "fa-solid fa-people-arrows", "oracion.jpg"));
        detalles.add(new serviciodetalles("Ministerio de intercesión",
                "Un grupo dedicado a la intercesión constante, cubriendo en oración a nuestros líderes, ministerios y a toda la obra de Dios.",
                "fa-solid fa-hand-holding-heart", "intercesion.jpg"));
        detalles.add(new serviciodetalles("Encuentro con la Palabra de Dios",
                "Espacios de enseñanza bíblica donde crecemos en el conocimiento de la Palabra y fortalecemos nuestra fe día a día.",
                "fa-solid fa-book-bible", "palabra.jpg"));

        model.addAttribute("detalles", detalles);
        return "servicios";
    }

    @GetMapping("/nosotros")
    public String mostrarNosotros(Model model) {
        List<Empresa> empresas = empresaRepository.findAll();
        Empresa miEmpresa = empresas.get(0);
        model.addAttribute("empresa", miEmpresa);
        return "nosotros";
    }

    @GetMapping("/faq")
    public String mostrarFaq() {
        return "faq";
    }



    @GetMapping("/testimonios")
    public String mostrarTestimonios(Model model, java.security.Principal principal) {
        model.addAttribute("testimonios", testimonioRepository.findAll());
        model.addAttribute("nuevoTestimonio", new testimonio());
        return "testimonios";
    }

    @PostMapping("/testimonios")
    public String agregarTestimonio(@Valid @ModelAttribute("nuevoTestimonio") testimonio nuevoTestimonio,
                                    BindingResult result,
                                    Model model,
                                    java.security.Principal principal) {
        if (result.hasErrors()) {
            model.addAttribute("testimonios", testimonioRepository.findAll());
            return "testimonios";
        }

        Usuario usuario = usuarioRepository.findByCorreo(principal.getName())
                .orElseThrow();
        nuevoTestimonio.setUsuario(usuario);
        testimonioRepository.save(nuevoTestimonio);
        return "redirect:/testimonios";
    }
}