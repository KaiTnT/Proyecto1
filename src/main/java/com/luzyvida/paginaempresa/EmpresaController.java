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
            servicios.add("Energía solar");
            servicios.add("Consultoría energética");
            servicios.add("Mantenimiento eléctrico");

            Empresa miEmpresa = new Empresa("Luz y Vida", 2015, true, "Av. Principal 123", servicios, "555-1234", "contacto@luzyvida.com");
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
        detalles.add(new serviciodetalles("Energía solar",
                "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Instalamos paneles solares de alta eficiencia adaptados a las necesidades de tu hogar o negocio.",
                "fa-solid fa-solar-panel", "energia-solar.jpg"));
        detalles.add(new serviciodetalles("Consultoría energética",
                "Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Analizamos tu consumo actual y diseñamos un plan de eficiencia energética a medida.",
                "fa-solid fa-chart-line", "consultoria.jpg"));
        detalles.add(new serviciodetalles("Mantenimiento eléctrico",
                "Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Ofrecemos revisiones periódicas y soporte técnico para garantizar la seguridad de tus instalaciones.",
                "fa-solid fa-screwdriver-wrench", "mantenimiento.jpg"));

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

    @GetMapping("/galeria")
    public String mostrarGaleria() {
        return "galeria";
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