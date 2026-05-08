package com.example.lab05_20230420.Controller;

import com.example.lab05_20230420.Entity.Customer;
import com.example.lab05_20230420.Repository.CustomerRepository;
import com.example.lab05_20230420.Repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;


@Controller
public class ProductController {
    private final ProductRepository productRepo;
    public ProductController(ProductRepository productRepo) {
        this.productRepo = productRepo;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("lista", productRepo.findAll());
        return "productos/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(@ModelAttribute("product") Customer customer) {
        return "productos/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id,
                         @ModelAttribute("customer") Customer customer,
                         Model model,
                         RedirectAttributes ra) {

        Optional<Customer> opt = customerRepo.findById(id); //estudianteRepo.findById(id) — busca en la BD el estudiante con ese id.
        //Devuelve un Optional porque el id podría no existir.

        if (opt.isEmpty()) { //if (opt.isEmpty()) — si no existe ese id, redirige al listado con mensaje de error. Esto lo piden casi todos los labs.
            ra.addFlashAttribute("error", "Cliente no encontrado.");
            return "redirect:/clientes";
        }

        model.addAttribute("cliente", opt.get()); // sobreescribe el objeto vacío
        return "clientes/formulario"; // mismo HTML que nuevo
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("customer") Customer customer,
                          BindingResult br,
                          Model model,
                          RedirectAttributes ra) {

        if (br.hasErrors()) {
            return "clientes/formulario";
        }
        customerRepo.save(customer);

        return "redirect:/clientes";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id, RedirectAttributes ra) {
        customerRepo.deleteById(id);
        return "redirect:/clientes";
    }
}
