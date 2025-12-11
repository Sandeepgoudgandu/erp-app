package com.example.erp.controller;
import com.example.erp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;
@Controller
public class AuthController {
 @Autowired UserService svc;
 @GetMapping("/") public String loginPage(){ return "login"; }
 @PostMapping("/login")
 public String login(@RequestParam String username,@RequestParam String password,HttpSession s,Model m){
   if(svc.validate(username,password)){ s.setAttribute("user",username); return "redirect:/home"; }
   m.addAttribute("error","Invalid"); return "login";
 }
 @GetMapping("/logout") public String logout(HttpSession s){ s.invalidate(); return "redirect:/"; }
}
