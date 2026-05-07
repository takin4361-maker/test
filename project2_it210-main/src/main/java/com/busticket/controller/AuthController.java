package com.busticket.controller;

import com.busticket.dto.RegisterDTO;
import com.busticket.entity.User;
import com.busticket.service.AuthService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private AuthService authService;

    @GetMapping("/login")
    public String showLoginForm() {
        return "auth/login";
    }

    @PostMapping("/login")
    public String processLogin(@RequestParam String username, @RequestParam String password, HttpSession session, Model model) {
        User user = authService.login(username, password);
        if (user != null) {
            session.setAttribute("loggedInUser", user);

            if ("ADMIN".equals(user.getRole())) return "redirect:/admin/buses";
            if ("STAFF".equals(user.getRole())) return "redirect:/staff/tickets";
            return "redirect:/";
        }
        model.addAttribute("error", "Sai tài khoản hoặc mật khẩu");
        return "auth/login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute("loggedInUser");
        return "redirect:/login";
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("registerDTO", new RegisterDTO());
        return "auth/register";
    }

    @PostMapping("/register")
    public String processRegister(@Valid @ModelAttribute("registerDTO") RegisterDTO registerDTO,
                                  BindingResult bindingResult,
                                  Model model) {

        if (bindingResult.hasErrors()) {
            return "auth/register";
        }

        if (!registerDTO.getPasswordHash().equals(registerDTO.getConfirmPassword())) {
            model.addAttribute("error", "Mật khẩu xác nhận không khớp!");
            return "auth/register";
        }

        try {
            User user = new User();
            user.setUsername(registerDTO.getUsername());
            user.setPasswordHash(registerDTO.getPasswordHash());
            user.setPhone(registerDTO.getPhone());
            user.setFullName(registerDTO.getUsername());

            authService.registerPassenger(user);
            return "redirect:/login?registered=true";
        } catch (Exception e) {
            model.addAttribute("error", "Tên đăng nhập này đã có người sử dụng!");
            return "auth/register";
        }
    }


    @GetMapping("/profile")
    public String showProfile(HttpSession session, Model model) {
        User currentUser = (User) session.getAttribute("loggedInUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", currentUser);
        return "passenger/profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(@ModelAttribute User updatedData, HttpSession session) {
        User currentUser = (User) session.getAttribute("loggedInUser");
        if (currentUser != null) {
            currentUser.setFullName(updatedData.getFullName());
            currentUser.setPhone(updatedData.getPhone());
            currentUser.setEmail(updatedData.getEmail());

            authService.updateProfile(currentUser);

            session.setAttribute("loggedInUser", currentUser);
        }
        return "redirect:/profile?success=true";
    }
}