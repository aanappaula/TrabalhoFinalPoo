//package com.fastresume.fastresume.controller;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.servlet.ModelAndView;
//import org.springframework.web.bind.annotation.RequestMapping;
//import com.fastresume.fastresume.service.IAService;
//
//@Controller
//@RequestMapping("/")
//public class AIController {
//
//    private final IAService iaService;
//
//    public AIController(IAService iaService) {
//        this.iaService = iaService;
//    }
//
//    @GetMapping
//    public ModelAndView index(@RequestParam(required = false) String texto) {
//        var mv = new ModelAndView("index");
//
//        if (texto != null && !texto.isBlank()) {
//            mv.addObject("texto", texto);
//            mv.addObject("resumo", iaService.gerarResumo(texto));
//        }
//
//        return mv;
//    }
//}
