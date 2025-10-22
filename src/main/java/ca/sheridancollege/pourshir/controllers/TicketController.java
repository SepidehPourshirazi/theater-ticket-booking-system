//package ca.sheridancollege.pourshir.controllers;
//
//import ca.sheridancollege.pourshir.beans.Ticket;
//import ca.sheridancollege.pourshir.database.DatabaseAccess;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.Authentication;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
////import java.security.Principal;
//import java.util.List;
//
//@Controller
//public class TicketController {
//
//    @Autowired
//    private DatabaseAccess da;
////
////    @GetMapping("/addTicket")
////    public String addTicket(Model model) {
////        model.addAttribute("ticket", new Ticket());
////        model.addAttribute("guests", da.getGuests());
////        return "addTicket";
////    }
//
//    @PostMapping("/insertTicket")
//    public String insertTicket(@ModelAttribute Ticket ticket) {
//        da.insertTicket(ticket);
//        return "redirect:/viewTickets";
//    }
//
//    @GetMapping("/viewTickets")
//    public String viewTickets(Model model, Authentication authentication) {
//        String username = authentication.getName();
//        List<Ticket> tickets;
//        if (authentication.getAuthorities().stream().anyMatch(r -> r.getAuthority().equals("ROLE_VENDOR"))) {
//            tickets = da.getAllTickets();
//        } else {
//            tickets = da.getTicketsByUsername(username);
//        }
//        model.addAttribute("tickets", tickets);
//        return "viewTickets";
//    }
//
//    @GetMapping("/editTicket/{id}")
//    public String editTicket(@PathVariable Long id, Model model) {
//        Ticket ticket = da.getTicketById(id);
//        model.addAttribute("ticket", ticket);
//        return "editTicket";
//    }
//
//    @PostMapping("/updateTicket")
//    public String updateTicket(@ModelAttribute Ticket ticket) {
//        da.updateTicket(ticket);
//        return "redirect:/viewTickets";
//    }
//
//    @GetMapping("/deleteTicket/{id}")
//    public String deleteTicket(@PathVariable Long id) {
//        da.deleteTicket(id);
//        return "redirect:/viewTickets";
//    }
//
//
//  
//
//    @GetMapping("/addTicket")
//    public String addTicketForm() {
//        return "addTicket";
//    }
//
//}
//
package ca.sheridancollege.pourshir.controllers;


import ca.sheridancollege.pourshir.beans.Ticket;
import ca.sheridancollege.pourshir.beans.User;
import ca.sheridancollege.pourshir.database.DatabaseAccess;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TicketController {
	
	 Logger logger = LoggerFactory.getLogger(TicketController.class);

    @Autowired
    @Lazy
    private DatabaseAccess da;

    @GetMapping("/addTicket")
    public String addTicketForm(Model model, Authentication authentication) {
    	User currentUser =  da.findUserAccount(authentication.getName());
    	model.addAttribute("isAdmin", false);
    	Ticket ticket = new Ticket();
    	   if (currentUser.getRole().equals("ROLE_VENDOR")) {
       		List<User> users =  da.getAllUsers();       		
       		model.addAttribute("users", users);
       		model.addAttribute("isAdmin", true);
    	   }
    	 model.addAttribute("ticket", ticket);
         return "addTicket";

    }

    @PostMapping("/addTicket")
    public String addTicket(@ModelAttribute Ticket ticket, Authentication authentication) {
    	User currentUser =  da.findUserAccount(authentication.getName());
    	if (currentUser.getRole().equals("ROLE_VENDOR")) {
    		
    	}else {
    		ticket.setUserId(currentUser.getUserId());
    	}
    	da.insertTicket(ticket);
        return "redirect:/viewTickets";
    }

    @GetMapping("/viewTickets")
    public String viewTickets(Model model, Authentication authentication) {
    	User currentUser =  da.findUserAccount(authentication.getName());
    	List<Ticket> list;
    	if (currentUser.getRole().equals("ROLE_VENDOR")) {
    		 list= da.getAllTickets();
        } else {
        	list = da.getTicketsByUserId(currentUser.getUserId());
        }
    	if (list.size()==0) return "noTickets";
        model.addAttribute("tickets", list);
        this.logger.info("====>" + list);
        return "viewTickets";
    }
    
//    @GetMapping("/viewGuestTickets")
//    public String viewGuestTickets(Model model) {
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//        String username = auth.getName();
//
    
    //        boolean hasTickets = da.hasTickets(username);
//        if (hasTickets) {
//            List<Ticket> tickets = da.getTicketsByUsername(username);
//            model.addAttribute("tickets", tickets);
//            return "viewGuestTickets";
//        } else {
//            return "noTickets";
//        }
//            		// Redirect to a page indicating no tickets
//        }
//    

  @GetMapping("/editTicket/{id}")
  public String editTicket(@PathVariable Long id, Model model) {
      Ticket ticket = da.getTicketById(id);
      model.addAttribute("ticket", ticket);
      return "editTicket";
  }

  @PostMapping("/editTicket")
  public String updateTicket(@ModelAttribute Ticket ticket, Authentication authentication) {
      
      User currentUser =  da.findUserAccount(authentication.getName());
	  ticket.setUserId(currentUser.getUserId());
	  da.updateTicket(ticket);
      return "redirect:/viewTickets";
  }

  @GetMapping("/deleteTicket/{id}")
  public String deleteTicket(@PathVariable Long id) {
      this.logger.info("===>" + id.toString());
	  da.deleteTicket(id);
      return "redirect:/viewTickets";
  }
  
  @GetMapping("/noTickets")
  public String noTicket() {
      
      return "noTickets";
  }
}

