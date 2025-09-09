package com.example.image;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;
import java.util.List;

@Controller
public class UserController {
    @Autowired
    private UserRepository userRepository;

    @GetMapping("/")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "registration";
    }

    @PostMapping("/register")
    public String processRegistration(@ModelAttribute User user, @RequestParam("imageFile") MultipartFile imageFile)
            throws IOException {
        if (imageFile != null && !imageFile.isEmpty()) {
            user.setImage(imageFile.getBytes());
        }
        userRepository.save(user);
        return "redirect:/showUsers";
    }

    // @GetMapping("/showUsers")
    // public String showAllUsers(Model model) {
    // model.addAttribute("users", userRepository.findAll());
    // return "user-list";
    // }

    // @GetMapping("/showUsers")
    // public String showAllUsers(Model model) {
    //     model.addAttribute("users", userRepository.findAll());
    //     return "user-list";
    // }

    @GetMapping("/showUsers")
    public String showAllUsers(Model model) {
        List<User> users = userRepository.findAll();
        for (User user : users) {
            if (user.getImage() != null) {
                String base64Image = Base64.getEncoder().encodeToString(user.getImage());
                user.setBase64Image(base64Image);
            }
        }
        model.addAttribute("users", users);
        return "user-list";
    }
}
