package com.fastresume.fastresume.controller;
import com.fastresume.fastresume.model.Resumo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import com.fastresume.fastresume.repository.ResumoRepository;
import com.fastresume.fastresume.service.IAService;

import java.time.LocalDateTime;

@Controller
public class ResumoController {

    private final IAService iaService;
    private final ResumoRepository resumoRepository;

    public ResumoController(IAService iaService, ResumoRepository resumoRepository) {
        this.iaService = iaService;
        this.resumoRepository = resumoRepository;
    }

    // Página inicial
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Envia texto para IA
    @PostMapping("/gerar")
    public ModelAndView gerarResumo(@RequestParam String texto) {

        String resultado = iaService.gerarResumo(texto);

        var mv = new ModelAndView("resultado");
        mv.addObject("textoOriginal", texto);
        mv.addObject("resultadoIA", resultado);

        return mv;
    }

    // Salvar no banco
    @PostMapping("/salvar")
    public String salvarResumo(
            @RequestParam String textoOriginal,
            @RequestParam String resumoGerado
    ) {
        Resumo r = new Resumo();
        r.setTextoOriginal(textoOriginal);
        r.setResumoGerado(resumoGerado);
        r.setCriadoEm(LocalDateTime.now());

        resumoRepository.save(r);

        return "redirect:/historico";
    }

    // Histórico
    @GetMapping("/historico")
    public ModelAndView historico() {
        var mv = new ModelAndView("historico");
        mv.addObject("resumos", resumoRepository.findAll());
        return mv;
    }

    // Detalhes
    @GetMapping("/detalhes/{id}")
    public ModelAndView detalhes(@PathVariable Long id) {
        var mv = new ModelAndView("detalhes");
        mv.addObject("resumo", resumoRepository.findById(id).orElse(null));
        return mv;
    }

    // Deletar
    @GetMapping("/deletar/{id}")
    public String deletar(@PathVariable Long id) {
        resumoRepository.deleteById(id);
        return "redirect:/historico";
    }
}
