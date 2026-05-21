package com.login.gatologin;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    JwtService jwtService;

    @GetMapping("/")
    public String inicio() {

        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String usuario,
            @RequestParam String password,
            HttpServletResponse response,
            Model model
    ) {

        if (
                usuario.equals("yo")
                &&
                password.equals("1212")
        ) {

            String token =
                    jwtService.generarToken(usuario);

            Cookie cookie = new Cookie("jwt", token);

            cookie.setHttpOnly(true);

            cookie.setPath("/");

            response.addCookie(cookie);

            return "redirect:/home";
        }

        model.addAttribute(
                "error",
                "Datos incorrectos"
        );

        return "login";
    }

    @GetMapping("/home")
    public String home() {

        return "home";
    }

    @GetMapping("/logout")
    public String logout(
            HttpServletResponse response
    ) {

        Cookie cookie =
                new Cookie("jwt", null);

        cookie.setMaxAge(0);

        cookie.setPath("/");

        response.addCookie(cookie);

        return "redirect:/";
    }
}