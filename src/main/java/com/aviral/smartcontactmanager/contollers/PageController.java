package com.aviral.smartcontactmanager.contollers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
public class PageController {

    @RequestMapping("/home")
    public String Home(Model model) {
        System.out.println("Home Controller");
        model.addAttribute("name", "Substring Technologies");
        model.addAttribute("developedBy", "Aviral Kaushik");
        return "home";
    }
    
}
