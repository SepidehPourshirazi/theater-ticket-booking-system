package ca.sheridancollege.pourshir.controllers;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ca.sheridancollege.pourshir.beans.User;
import ca.sheridancollege.pourshir.database.DatabaseAccess;

@Controller
public class HomeController {
	
	Logger logger = LoggerFactory.getLogger(HomeController.class);

	@GetMapping("/")
    public String index(Model model, Authentication authentication) {
		
		model.addAttribute("isAuth", false);
		if (authentication != null) {
			this.logger.info("==>" + authentication.isAuthenticated());
			User currentUser =  da.findUserAccount(authentication.getName());
			model.addAttribute("username", currentUser.getUsername());
			model.addAttribute("isAuth", true);
		}
        return "home";
    }
    
    @GetMapping("/secure")
    public String secureIndex() {
        return "/secure/index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
    
    @GetMapping("/permission-denied")
    public String permissionDenied() {
        return "/permission-denied";
    }
    
    @GetMapping("/register")
    public String goRegistration (Model model) {
        model.addAttribute("user", new User());
        return "register";
    }
    
    @Autowired
    private DatabaseAccess da;
    @PostMapping("/register")
    public String regUser(@RequestParam String username,@RequestParam String password) {
        da.addUser(username, password);
        
        return "redirect:/";
    }
}