package br.com.fiap.ovnis.Ovni;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/ovni")
public class OvniController {

    private final OvniService ovniService;

    public OvniController(OvniService ovniService) {
        this.ovniService = ovniService;
    }

    @GetMapping
    public String index(Model model) {
        var ovnis = ovniService.findAll();
        model.addAttribute("ovnis", ovnis);
        return "index"; // nome do template Thymeleaf
    }

    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("ovni", new Ovni());
        return "form";
    }

    @PostMapping("/form")
    public String create(Ovni ovni, RedirectAttributes redirect) {
        ovniService.save(ovni);
        redirect.addFlashAttribute("message", "AVISTAMENTO CADASTRADO 👽");
        return "redirect:/ovni";
    }

    // --- NOVO MÉTODO DELETE ---
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        ovniService.deleteById(id);
        redirect.addFlashAttribute("message", "AVISTAMENTO EXCLUÍDO 👽");
        return "redirect:/ovni";
    }
}


