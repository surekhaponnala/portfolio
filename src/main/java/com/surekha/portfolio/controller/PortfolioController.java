package com.surekha.portfolio.controller;

import com.surekha.portfolio.entity.ContactMessage;
import com.surekha.portfolio.repository.ContactMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import com.surekha.portfolio.dto.ContactForm;
import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDateTime;
@Controller
public class PortfolioController {
    @Autowired
    private ContactMessageRepository contactMessageRepository;
    @GetMapping("/")
    public String home(){
        return "home";
    }
    @GetMapping("/about")
    public String about(){
        return "about";
    }
    @GetMapping("/projects")
    public String projects(){
        return "projects";
    }
//    @GetMapping("/contacts")
//    public String contactPage(Model model) {
//        model.addAttribute("contactForm", new ContactForm());
//        return "contacts";
//    }
@GetMapping("/contact")
public String contactPage(Model model) {
    if (!model.containsAttribute("contactForm")) {
        model.addAttribute("contactForm", new ContactForm());
    }
    return "contacts";
}


    //    @GetMapping("/contacts")
//    public String contacts(){
//        return "contacts";
//    }
//    @PostMapping("/contact")
//    public String handleContact(@RequestParam String name,@RequestParam String email,@RequestParam String message){
//        System.out.println("Name :" +name);
//        System.out.println("Email :" +email);
//        System.out.println("Message :" +message);
//        return "redirect:/contacts";
//    }
@PostMapping("/contact")
public String submitContact(
        @Valid @ModelAttribute("contactForm") ContactForm form,
        BindingResult result,
        Model model,
        RedirectAttributes redirectAttributes
) {
    if (result.hasErrors()) {
        return "contacts";
    }

//    System.out.println("Name: " + form.getName());
//    System.out.println("Email: " + form.getEmail());
//    System.out.println("Message: " + form.getMessage());
    ContactMessage message = new ContactMessage();
    message.setName(form.getName());
    message.setEmail(form.getEmail());
    message.setMessage(form.getMessage());

    contactMessageRepository.save(message);
//    model.addAttribute("success", "Message sent successfully!");
//    // clear form after success
//    model.addAttribute("contactForm", new ContactForm());
//    return "contacts";
    // flash attribute (exists ONLY for redirect)
    redirectAttributes.addFlashAttribute(
            "success",
            "Message sent successfully!"
    );
    return "redirect:/contact";
}
    @GetMapping("/admin/messages")
    public String viewMessages(Model model) {
        model.addAttribute(
                "messages",
                contactMessageRepository.findAll()
        );
        return "admin-messages";
    }

}
